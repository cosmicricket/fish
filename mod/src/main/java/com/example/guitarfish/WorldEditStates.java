package com.example.guitarfish;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

// WorldEdit keys each block state by the map of its settings. With thousands of true/false settings those
// keys nearly all hash alike, so every lookup crawls. This finds a state by counting instead of hashing.
public class WorldEditStates {
    // null leaves WorldEdit to do it its own way
    public static Map<?, ?> build(Object type) {
        try {
            ClassLoader loader = type.getClass().getClassLoader();
            Class<?> typeClass = Class.forName("com.sk89q.worldedit.world.block.BlockType", false, loader);
            if (!((String) typeClass.getMethod("id").invoke(type)).startsWith("guitarfish:")) return null;
            Class<?> stateClass = Class.forName("com.sk89q.worldedit.world.block.BlockState", false, loader);
            Class<?> propertyClass = Class.forName("com.sk89q.worldedit.registry.state.Property", false, loader);
            Object[] properties = ((List<?>) typeClass.getMethod("getProperties").invoke(type)).toArray();

            Method valuesOf = propertyClass.getMethod("getValues");
            Object[][] values = new Object[properties.length][];
            List<Map<Object, Integer>> places = new java.util.ArrayList<>();
            int[] stride = new int[properties.length];
            int total = 1;
            for (int i = 0; i < properties.length; i++) {
                values[i] = ((List<?>) valuesOf.invoke(properties[i])).toArray();
                Map<Object, Integer> place = new HashMap<>();
                for (int v = 0; v < values[i].length; v++) place.put(values[i][v], v);
                places.add(place);
                stride[i] = total;
                total *= values[i].length;
            }
            if (total < 1000) return null;

            Constructor<?> create = stateClass.getDeclaredConstructor(typeClass);
            create.setAccessible(true);
            Method set = stateClass.getDeclaredMethod("setState", propertyClass, Object.class);
            set.setAccessible(true);
            Method populate = stateClass.getDeclaredMethod("populate", Map.class);
            populate.setAccessible(true);
            Method settingsOf = stateClass.getMethod("getStates");

            Object[] states = new Object[total];
            for (int n = 0; n < total; n++) {
                states[n] = create.newInstance(type);
                for (int i = 0; i < properties.length; i++) {
                    set.invoke(states[n], properties[i], values[i][n / stride[i] % values[i].length]);
                }
            }
            Map<Object, Object> map = new Counted(properties, places, stride, states, settingsOf);
            for (Object state : states) populate.invoke(state, map);
            return map;
        } catch (ReflectiveOperationException | RuntimeException e) {
            org.slf4j.LoggerFactory.getLogger("guitarfish").warn("Leaving WorldEdit to list block states itself", e);
            return null;
        }
    }

    private static final class Counted extends AbstractMap<Object, Object> {
        private final Object[] properties, states;
        private final List<Map<Object, Integer>> places;
        private final int[] stride;
        private final Method settingsOf;

        Counted(Object[] properties, List<Map<Object, Integer>> places, int[] stride, Object[] states, Method settingsOf) {
            this.properties = properties;
            this.places = places;
            this.stride = stride;
            this.states = states;
            this.settingsOf = settingsOf;
        }

        @Override
        public Object get(Object key) {
            if (!(key instanceof Map<?, ?> wanted) || wanted.size() != properties.length) return null;
            int n = 0;
            for (int i = 0; i < properties.length; i++) {
                Integer place = places.get(i).get(wanted.get(properties[i]));
                if (place == null) return null;
                n += place * stride[i];
            }
            return states[n];
        }

        @Override
        public boolean containsKey(Object key) { return get(key) != null; }

        @Override
        public int size() { return states.length; }

        @Override
        public Collection<Object> values() { return Collections.unmodifiableList(Arrays.asList(states)); }

        @Override
        public Set<Map.Entry<Object, Object>> entrySet() {
            return new AbstractSet<>() {
                @Override
                public int size() { return states.length; }

                @Override
                public Iterator<Map.Entry<Object, Object>> iterator() {
                    return Arrays.stream(states).map(state -> {
                        try {
                            return (Map.Entry<Object, Object>) new SimpleImmutableEntry<>(settingsOf.invoke(state), state);
                        } catch (ReflectiveOperationException e) {
                            throw new IllegalStateException(e);
                        }
                    }).iterator();
                }
            };
        }
    }
}
