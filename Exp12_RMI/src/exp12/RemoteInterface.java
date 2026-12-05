/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
package exp12;
import java.rmi.*;

public interface RemoteInterface extends Remote {
	String processRequest(String clientId, int duration) throws RemoteException;
}
