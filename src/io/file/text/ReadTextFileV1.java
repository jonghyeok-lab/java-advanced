package io.file.text;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ReadTextFileV1 {

    private static final String PATH = "temp/hello2.txt";

    public static void main(String[] args) throws IOException {
        String writeStr = "abc\n가나다";

        Path path = Path.of(PATH);

        // 파일에 쓰기
        Files.writeString(path, writeStr, StandardCharsets.UTF_8);

        //파일 읽기
        String readStr = Files.readString(path);
        
        // 파일 한 줄 읽기
        List<String> lines = Files.readAllLines(path);
    }
}
