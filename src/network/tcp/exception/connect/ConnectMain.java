package network.tcp.exception.connect;

import java.io.IOException;
import java.net.*;

public class ConnectMain {

    public static void main(String[] args) throws IOException {
        // 연결 예외
        unknownHost1();
        unknownHost2();
        connectionRefused();

        // 타임아웃
        // 1. SocketTimeoutException TCP 연결 타임아웃
        // 2. SocketTimeoutException Read 타임아웃

        /**
         * - EOFException: 상대방이 연결 종료한 경우 데이터를 읽을때 → 연결을 끊어야 함.
         * - java.net.SocketException: Connection reset
         *     - RST 패킷을 받은 이후에 read() 호출
         * - java.net.SocketException: Broken piped
         *     - RST 패킷을 받은 이후에 write() 호출
         * - java.net.SocketException: Socked is closed
         *     - 자신이 소켓을 닫은 후에 read(), write() 호출
         */
    }

    // IP 서버에 접속은 했지만, 포트를 사용하지 않아서 TCP연결을 거절한다.
    // 네트워크 방화벽에서 이 예외를 발생.
    // 서버 컴퓨터의 OS는 TCP RST(Reset)이라는 패킷을 보내서 연결을 거절한다.

    private static void connectionRefused() throws IOException {
        try {
            Socket socket = new Socket("localhost", 45678);
        } catch (ConnectException e) {
            throw new RuntimeException(e);
        }
    }

    private static void unknownHost1() throws IOException {
        try {
            Socket socket = new Socket("1279.0.0.1", 123);
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }

    private static void unknownHost2() throws IOException {
        try {
            Socket socket = new Socket("google.com2", 123);
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }
}
