package com.example.guitarfish;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

// Gives the water lights their colours under Complementary shaders. On this computer only, each installed
// Complementary pack is copied to a second one named "... Water Lights" with our thirty three colours added.
final class ShaderPatch {
    private static final String MARK = " Water Lights";
    private static final int FIRST_BLOCK = 12000, FIRST_LIGHT = 100;

    static void run(Path shaderpacks) {
        if (!Files.isDirectory(shaderpacks)) return;
        List<Path> packs = new ArrayList<>();
        try (DirectoryStream<Path> all = Files.newDirectoryStream(shaderpacks)) {
            for (Path p : all) {
                String name = p.getFileName().toString();
                if (name.contains("Complementary") && !name.contains(MARK) && !name.endsWith(".txt")
                        && (name.endsWith(".zip") || Files.isDirectory(p))) packs.add(p);
            }
        } catch (IOException e) {
            System.out.println("[guitarfish] could not read shaderpacks: " + e);
            return;
        }
        for (Path pack : packs) {
            try {
                copy(pack);
            } catch (Exception e) {
                System.out.println("[guitarfish] could not add water light colours to " + pack.getFileName() + ": " + e);
            }
        }
    }

    private static void copy(Path pack) throws IOException {
        String name = pack.getFileName().toString();
        boolean zip = name.endsWith(".zip") && !Files.isDirectory(pack);
        String base = zip ? name.substring(0, name.length() - 4) : name;
        Path out = pack.resolveSibling(base + MARK + (zip ? ".zip" : ""));
        if (Files.exists(out)) return;
        Path work = pack.resolveSibling(base + MARK + ".part");
        delete(work);
        if (zip) {
            Files.copy(pack, work, StandardCopyOption.REPLACE_EXISTING);
            try (FileSystem inside = FileSystems.newFileSystem(work)) {
                patch(inside.getPath("shaders"));
            }
        } else {
            try (Stream<Path> files = Files.walk(pack)) {
                for (Path from : (Iterable<Path>) files::iterator) {
                    Path to = work.resolve(pack.relativize(from));
                    if (Files.isDirectory(from)) Files.createDirectories(to);
                    else Files.copy(from, to, StandardCopyOption.REPLACE_EXISTING);
                }
            }
            patch(work.resolve("shaders"));
        }
        Files.move(work, out);
        // the new copy starts with the same settings
        Path settings = pack.resolveSibling(name + ".txt");
        if (Files.exists(settings)) Files.copy(settings, pack.resolveSibling(out.getFileName() + ".txt"), StandardCopyOption.REPLACE_EXISTING);
        System.out.println("[guitarfish] made shader pack " + out.getFileName());
    }

    private static void delete(Path p) throws IOException {
        if (!Files.exists(p)) return;
        try (Stream<Path> files = Files.walk(p)) {
            for (Path f : files.sorted(java.util.Comparator.reverseOrder()).toList()) Files.delete(f);
        }
    }

    private static void patch(Path shaders) throws IOException {
        Path blocks = shaders.resolve("block.properties");
        Path voxels = shaders.resolve("lib/voxelization/lightVoxelization.glsl");
        Path colours = shaders.resolve("lib/colors/blocklightColors.glsl");
        int count = WaterColors.IDS.length;

        StringBuilder ids = new StringBuilder("\n# guitarfish water lights\n");
        StringBuilder table = new StringBuilder();
        for (int i = 0; i < count; i++) {
            ids.append("block.").append(FIRST_BLOCK + i * 2).append("=guitarfish:").append(WaterColors.IDS[i]).append("_light\n");
            float[] c = light(WaterColors.TINT[i]);
            table.append("\t\tif (mat == ").append(FIRST_LIGHT + i).append(") return vec4(vec3(")
                    .append(c[0]).append(", ").append(c[1]).append(", ").append(c[2]).append("), 0.0);\n");
        }
        insert(colours, "vec4 GetSpecialBlocklightColor(int mat) {", "\n\tif (mat >= " + FIRST_LIGHT + " && mat < "
                + (FIRST_LIGHT + count) + ") {\n" + table + "\t}\n");
        insert(voxels, "int GetVoxelIDs(int mat) {", "\n        if (mat >= " + FIRST_BLOCK + " && mat < "
                + (FIRST_BLOCK + count * 2) + ") return " + FIRST_LIGHT + " + (mat - " + FIRST_BLOCK + ") / 2;\n");
        Files.write(blocks, (Files.readString(blocks, StandardCharsets.ISO_8859_1) + ids).getBytes(StandardCharsets.ISO_8859_1));
    }

    private static void insert(Path file, String after, String text) throws IOException {
        String s = Files.readString(file, StandardCharsets.ISO_8859_1);
        int at = s.indexOf(after);
        if (at < 0) throw new IOException("this version of the pack is laid out differently: " + file.getFileName());
        at += after.length();
        Files.write(file, (s.substring(0, at) + text + s.substring(at)).getBytes(StandardCharsets.ISO_8859_1));
    }

    // the water colour as a light: pushed a little toward its own hue, brightest channel at four
    static float[] light(int tint) {
        float[] c = { (tint >> 16 & 255) / 255.0F, (tint >> 8 & 255) / 255.0F, (tint & 255) / 255.0F };
        float top = Math.max(c[0], Math.max(c[1], c[2]));
        for (int i = 0; i < 3; i++) c[i] = Math.round(Math.pow(c[i] / top, 1.6D) * 400.0D) / 100.0F;
        return c;
    }
}
