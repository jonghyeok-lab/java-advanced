package network.tcp.v1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import static util.MyLogger.log;

public class ServerV1 {
    private static final int PORT = 12345;

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT); // 서버 소켓만으로 TCP 연결 완료
        log("서버 시작 리스닝 포트 : " + PORT);

        Socket socket = serverSocket.accept(); // 이미 연결된 TCP 연결 정보 기반으로 서버측에 소켓 객체 생성
        DataInputStream input = new DataInputStream(socket.getInputStream());
        DataOutputStream output = new DataOutputStream(socket.getOutputStream());

        String received = input.readUTF();
        log("client -> server: " + received);

        String toSend = received + " world!";
        output.writeUTF(toSend);
        log("client <- server : " + toSend);

        input.close();
        output.close();
        socket.close();
        serverSocket.close();
    }
}
