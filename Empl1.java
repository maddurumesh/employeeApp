package employeeApp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public class Empl1 {
	public static void main(String[] args) throws IOException {
		URL l1 = new URL("https://www.geeksforgeeks.org/dsa/dsa-tutorial-learn-data-structures-and-algorithms/");
		BufferedReader br = new BufferedReader(new InputStreamReader(l1.openStream()));
		String msg = null;
		while ((msg = br.readLine()) != null) {
			System.out.println(msg);
		}

	}

}
