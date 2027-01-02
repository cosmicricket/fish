package com.example.guitarfish;

// all of its work happens on the player's own screen, see CameraClient
class CameraItem extends ToolItem {
    @Override
    String help() { return "Left click: take a photo without the screen overlay. Pinch or scroll to zoom, right click to reset. Press - for full screen camera mode, press - again to leave."; }
}
