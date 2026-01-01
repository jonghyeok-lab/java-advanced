package io.file;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class CreateFileV2 {

    public static void main(String[] args) throws IOException {
        FileOutputStream fos = new FileOutputStream("file_name");
        OutputStreamWriter osw = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
        osw.write("ABC");

        FileWriter fw = new FileWriter("file_name");
        fw.write("ABC");

        PrintWriter pw = new PrintWriter("file_name");
        PrintStream ps = new PrintStream("file_name");
        ps.println(3);

        DataOutputStream dos = new DataOutputStream(fos);
        dos.write(100);
    }
}
