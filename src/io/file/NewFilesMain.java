package io.file;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NewFilesMain {
    public static void main(String[] args) {
        // 파일 만들기
        Path file = Path.of("temp/file.txt");
        try {
            Files.createFile(file);
        } catch (FileAlreadyExistsException e) {
            System.out.println("File already exists");
        } catch (IOException e) {
            System.out.println("IOException");
        }

        // 디렉토리 만들기
        Path directory = Path.of("temp/myFile");
        try {
            Files.createDirectory(directory);
        } catch (IOException e) {
            System.out.println("Directory already exists");
        }
        // 파일인지 확인
        System.out.println("Files.isRegularFile(file) = " + Files.isRegularFile(file));

        // 디렉토리인지 확인
        System.out.println("Files.isDirectory(directory) = " + Files.isDirectory(directory));
        // 파일 이름
        System.out.println("file.getFileName() = " + file.getFileName());
        System.out.println("file.getName(1) = " + file.getName(0));
        System.out.println("file.getName(1) = " + file.getName(1));
        System.out.println("file.getName(1) = " + file.getName(2));
        // 파일 사이즈
        try {
            System.out.println("Files.size(file) = " + Files.size(file));
        } catch (IOException e) {
            System.out.println("IOException");
        }
        // 파일 경로 변경
        Path newFile = Path.of("temp/newFile.txt");
        try {
            Files.move(file, newFile);
        } catch (IOException e) {
            System.out.println("File already exists");
        }
    }
}
