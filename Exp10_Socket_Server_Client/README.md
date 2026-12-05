# Exp10 - Socket Programming (Server and Client)

## Program

### `src/classexercises/cls2.java`

```java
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
```

### `src/clexp3/demo.java`

```java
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
```

## Output

**Server 1**

![Server 1](output/server-1.png)

**Client 1**

![Client 1](output/client-1.png)

**Server 2**

![Server 2](output/server-2.png)

**Client 2**

![Client 2](output/client-2.png)

**Client 3**

![Client 3](output/client-3.png)

**Server 4**

![Server 4](output/server-4.png)

**Client 4**

![Client 4](output/client-4.png)

**Client 5**

![Client 5](output/client-5.png)

**Server 6**

![Server 6](output/server-6.png)

**Server 7**

![Server 7](output/server-7.png)

**Client 7**

![Client 7](output/client-7.png)

**Server 8**

![Server 8](output/server-8.png)

**Server 9**

![Server 9](output/server-9.png)

**Server 10**

![Server 10](output/server-10.png)

**Client 10**

![Client 10](output/client-10.png)
