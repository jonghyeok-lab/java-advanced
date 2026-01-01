package io.file;

import java.io.File;
import java.io.IOException;

public class OldFileMain {

    public static void main(String[] args) throws IOException {
        File file = new File("temp/example.txt");
        File directory = new File("temp/exampleDir");
        // 파일 존재 여부 확인
        System.out.println("File exists: " + file.exists());
        // 파일 생성
        System.out.println("file.createNewFile() = " + file.createNewFile());

        // 디렉토리 생성
        System.out.println("directory.mkdir() = " + directory.mkdir());

        // 파일 삭제
//        System.out.println("file.delete() = " + file.delete());

        // 파일인지 확인
        System.out.println("file.isFile() = " + file.isFile());
        // 디렉토리인지 확잉
        System.out.println("directory.isDirectory() = " + directory.isDirectory());
        // 파일 이름 확인
        System.out.println("file.getName() = " + file.getName());
        // 파일 크기
        System.out.println("file.length() = " + file.length());

        // 파일 이름 변경
        File renameFile = new File("temp/test.txt");
        System.out.println("file.renameTo(renameFile) = " + file.renameTo(renameFile));
    }
}
