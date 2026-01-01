package io.file.copy;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class CreateCopyFile {

    public static void main(String[] args) throws IOException {
        // Stream 사용해서 파일 복사 (파일 -> 자바(byte) -> 파일)
        FileInputStream fis = new FileInputStream("temp/file.dat");
        FileOutputStream fos = new FileOutputStream("temp/newfile.dat");

        byte[] bytes = fis.readAllBytes();
        fos.write(bytes);

        // transferTo  (파일 -> 자바(byte) -> 파일) 최적화
        fis.transferTo(fos);

        // Files 사용해서 파일 복사 (파일 -> 파일), OS의 파일 복사 기능
        Path source = Path.of("temp/file.dat");
        Path target = Path.of("temp/newfile.dat");

        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);

        // ===
        fis.close();
        fos.close();
    }

}
