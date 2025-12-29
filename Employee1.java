package employeeApp;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Employee1 {
	public static void main(String args[]) throws InterruptedException, IOException {
		ServerSocket ss = new ServerSocket(123);
		System.out.println("Server is started at 123 port");
		Socket clientSocket = ss.accept();
		System.out.println("client is connected.." + clientSocket.getInetAddress());
		OutputStream os = clientSocket.getOutputStream();
		PrintStream ps = new PrintStream(os, true);
		ps.println("Hey i am server  how are you");
		System.out.println("Mesage sent");
	}

}
