package com.attendance;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MainServer {
    public static void main(String[] args) throws Exception {
        // ensure attendance file exists
        Files.createDirectories(Paths.get("known_faces"));
        Files.createFile(Paths.get("attendance.txt")); // will throw if exists; catch below
    }
}
