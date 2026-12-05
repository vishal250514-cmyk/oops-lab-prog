/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package classexercises;
import java.net.*;
import java.util.Scanner;
import java.io.*;

// SERVER
public class cls2 {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);
		System.out.println("Server:");
		System.out.println("Enter the number of test case:");
		int n = sc.nextInt();
		switch(n) {
		case 1:
			ServerSocket a = new ServerSocket(5000);
			Socket sa1=a.accept();
			DataInputStream ain = new DataInputStream(sa1.getInputStream());
			String msg = ain.readUTF();
			System.out.println("Received:"+msg);
			sa1.close();
			a.close();
			ain.close();
			break;
		case 2:
			ServerSocket b = new ServerSocket(5000);
			Socket sa2 = b.accept();
			System.out.println("Server: Client Connected");
			b.close();
			sa2.close();
			break;
		case 3:
			break;
		case 4:
			ServerSocket d = new ServerSocket(5000);
			Socket sa4=d.accept();
			DataInputStream din = new DataInputStream(sa4.getInputStream());
			DataOutputStream dout = new DataOutputStream(sa4.getOutputStream());
			String msg1 = din.readUTF();
			System.out.println("Received:"+msg1);
			dout.writeUTF("Welcome Client");
			sa4.close();
			d.close();
			din.close();
			dout.close();
			break;
		case 5:
			ServerSocket e = new ServerSocket(5000);
			Socket sa5=e.accept();
			sa5.close();
			e.close();
			break;
		case 6:
			ServerSocket f = new ServerSocket(5000);
			ServerSocket f1 = new ServerSocket(5000);
			f.close();
			f1.close();
			break;
		case 7:
			ServerSocket g = new ServerSocket(5000);
			Socket sa7=g.accept();
			DataInputStream gin = new DataInputStream(sa7.getInputStream());
			DataOutputStream gout = new DataOutputStream(sa7.getOutputStream());
			String msg2 = gin.readUTF();
			System.out.println("Received:"+msg2);
			gout.writeUTF("Welcome Client");
			sa7.close();
			g.close();
			gin.close();
			gout.close();
			System.out.println("Connection Closed");
			break;
		case 8:
			InetAddress local = InetAddress.getLocalHost();
			System.out.println(local.getHostName());
			System.out.println(local.getHostAddress());
			break;
		case 9:
			ServerSocket h = new ServerSocket(5000);
			Socket sa9 = h.accept();
			DataInputStream hin = new DataInputStream(sa9.getInputStream());
			String msg3 =hin.readUTF();
			if(msg3.isEmpty()) {
				System.out.println("Received: (blank)");
			}
			else {
				System.out.println("Received: "+msg3);
			}
			h.close();
			sa9.close();
			hin.close();
			break;
		case 10:
			ServerSocket i = new ServerSocket(5000);
			i.setSoTimeout(5000);
			boolean cw = true;
			while(cw) {
				try {
					Socket sa10 = i.accept();
					DataInputStream iin = new DataInputStream(sa10.getInputStream());
					System.out.println("Hello "+iin.readUTF());
				}catch(SocketTimeoutException er) {
					cw=false;
				}
			}
			i.close();
			break;
		default:
			System.out.println("Wrong Number!");
		}
		System.out.println("----------------------");
		System.out.println("VISHAL K ");
		System.out.println("2117250020514");
		System.out.println("----------------------");
		sc.close();
	}
}
