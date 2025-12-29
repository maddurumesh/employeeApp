package employeeApp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientExample {
	public static void main(String args[]) throws IOException {
		DatagramSocket ds = new DatagramSocket();
		String msg = "he UDP Server!";
		byte[] data = msg.getBytes();
		DatagramPacket dp = new DatagramPacket(data, data.length, InetAddress.getByName("localhost"), 999);
		ds.send(dp);
		ds.close();
	}
}
