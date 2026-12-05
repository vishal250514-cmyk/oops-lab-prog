/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package clexp3;
import java.net.*;
import java.util.Scanner;
import java.io.*;

// CLIENT
public class demo {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);
		System.out.println("Client:");
		System.out.println("Enter the number of test case:");
		int n = sc.nextInt();
		switch(n) {
		case 1:
			Socket a = new Socket("localhost",5000);
			DataOutputStream out = new DataOutputStream(a.getOutputStream());
			out.writeUTF("Hello Server");
			a.close();
			out.close();
			break;
		case 2:
			Socket b = new Socket("localhost",5000);
			System.out.println("Client: Connectedd Successfully");
			b.close();
			break;
		case 3:
			try {
				Socket c = new Socket("localhost",5000);
				System.out.println("Client: Connectedd Successfully");
				c.close();
			}
			catch(ConnectException err) {
				System.out.println("Unable to connect to the server ");
			}
			break;
		case 4:
			Socket d = new Socket("localhost",5000);
			DataOutputStream dout = new DataOutputStream(d.getOutputStream());
			DataInputStream din = new DataInputStream(d.getInputStream());
			dout.writeUTF("Hello Server");
			System.out.println("Reply:"+din.readUTF());
			d.close();
			dout.close();
			break;
		case 5:
			try(Socket e = new Socket("localhost",6000);){
				e.close();
			}
			catch(ConnectException e) {
				System.out.println("Invalid Server Connection");
			}
			break;
		case 6:
			break;
		case 7:
			Socket g = new Socket("localhost",5000);
			DataOutputStream gout = new DataOutputStream(g.getOutputStream());
			DataInputStream gin = new DataInputStream(g.getInputStream());
			gout.writeUTF("Hello Server");
			System.out.println("Reply:"+gin.readUTF());
			g.close();
			gout.close();
			System.out.println("Socket Closed");
			break;
		case 8:
			InetAddress local = InetAddress.getLocalHost();
			System.out.println(local.getHostName());
			System.out.println(local.getHostAddress());
			break;
		case 9:
			Socket h = new Socket("localhost",5000);
			DataOutputStream hout = new DataOutputStream(h.getOutputStream());
			hout.writeUTF("");
			h.close();
			hout.close();
			break;
		case 10:
			Socket i = new Socket("localhost",5000);
			DataOutputStream iout = new DataOutputStream(i.getOutputStream());
			iout.writeUTF("Client 1");
			i.close();
			iout.close();
			Socket i1= new Socket("localhost",5000);
			DataOutputStream i1out = new DataOutputStream(i1.getOutputStream());
			i1out.writeUTF("Client 2");
			i1.close();
			i1out.close();
			break;
		default:
			System.out.println("Wrong Number!");
		}
		System.out.println("----------------------");
		System.out.println(" VISHAL .K ");
		System.out.println("2117250020514 ");
		System.out.println("----------------------");
		sc.close();
	}
}
