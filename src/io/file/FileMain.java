package io.file;

import java.io.File;
import java.io.IOException;

public class FileMain {
    public static void main(String[] args) throws IOException {
        File file = new File("temp/..");
        System.out.println("file.getAbsolutePath() = " + file.getAbsolutePath());
        System.out.println("file.getCanonicalPath() = " + file.getCanonicalPath());

        for (File listFile : file.listFiles()) {
            System.out.println((listFile.isFile() ? "F" : "D") + " | " + listFile.getName());
        }
    }
}
