# Exp12 - Remote Method Invocation (RMI)

## Program

### `src/exp12/RMIClient.java`

```java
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
```

### `src/exp12/RMIServer.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package exp12;
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RMIServer extends UnicastRemoteObject implements RemoteInterface
{
	static AtomicInteger count = new AtomicInteger(0);

	public RMIServer() throws RemoteException {
		super(1100);
	}

	public String processRequest(String clientId, int duration) throws RemoteException {
		int request = count.incrementAndGet();
		String threadName = "Thread-" + request;
		System.out.println(threadName + " processing request " + request + " from " + clientId);
		try {
			Thread.sleep(duration);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new RemoteException("Interrupted", e);
		}
		System.out.println(threadName + " completed");
		return "Request " + request + " completed";
	}

	public static void main(String[] args) {
		System.out.println("--------------------------------");
		System.out.println("Name: VISHAL K");
		System.out.println("Reg no: 2117250020514");
		System.out.println("--------------------------------");
		try {
			System.setProperty("java.rmi.server.hostname", "127.0.0.1");
			Registry registry = LocateRegistry.createRegistry(1099);
			RMIServer server = new RMIServer();
			registry.rebind("TaskServer", server);
			System.out.println("RMI Server started...");
			System.out.println("Waiting for remote clients...");
		} catch (Exception e) {
			System.out.println("java.rmi.server.ExportException Port already in use");
		}
	}
}
```

### `src/exp12/RemoteInterface.java`

```java
/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package exp12;
import java.rmi.*;

public interface RemoteInterface extends Remote {
	String processRequest(String clientId, int duration) throws RemoteException;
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

**Server 3**

![Server 3](output/server-3.png)

**Server 4**

![Server 4](output/server-4.png)

**Server 5**

![Server 5](output/server-5.png)

**Server 6**

![Server 6](output/server-6.png)

**Server 7**

![Server 7](output/server-7.png)

**Client 7**

![Client 7](output/client-7.png)

**Server 8**

![Server 8](output/server-8.png)

**Client 8**

![Client 8](output/client-8.png)

**Server 9**

![Server 9](output/server-9.png)

**Client 9**

![Client 9](output/client-9.png)
