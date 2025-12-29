package employeeApp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ServerExample {
	public static void main(String args[]) throws IOException {
		try (DatagramSocket ds = new DatagramSocket(999)) {
			byte[] buffer = new byte[1024];
			DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
			System.out.println("UDpServer is Wiating");
			ds.receive(dp);
			String msg = new String(dp.getData(), 0, dp.getLength());
			System.out.println("recived:" + msg);
		}

	}
}