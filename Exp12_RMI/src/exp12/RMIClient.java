/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package exp12;
import java.rmi.*;

public class RMIClient {
	public static void main(String[] args) {
		System.out.println("--------------------------------");
		System.out.println("Name: VISHAL K");
		System.out.println("Reg. no: 2117250020514");
		System.out.println("--------------------------------");
		try {
			RemoteInterface obj = (RemoteInterface) Naming.lookup("rmi://127.0.0.1:1099/TaskServer");
			String clientId = args.length > 0 ? args[0] : "Client-C";
			int duration = args.length > 1 ? Integer.parseInt(args[1]) : 2000;
			System.out.println(clientId + ": Request sent");
			String result = obj.processRequest(clientId, duration);
			System.out.println(clientId + ": " + result);
		} catch (Exception e) {
			System.out.println("Client error: java.rmi.ConnectException");
		}
	}
}
