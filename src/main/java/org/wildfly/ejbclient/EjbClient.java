package org.wildfly.ejbclient;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class EjbClient {

    public static void main(String[] args) throws Exception {
        final Hashtable<String, String> jndiProperties = new Hashtable<>();
        jndiProperties.put(Context.URL_PKG_PREFIXES, "org.jboss.ejb.client.naming");
        jndiProperties.put(Context.INITIAL_CONTEXT_FACTORY, "org.jboss.naming.remote.client.InitialContextFactory");
        // If not using jboss-ejb-client.properties, specify host and port here
        // jndiProperties.put(Context.PROVIDER_URL, "http-remoting://YOUR_WILDFLY_HOST:8080");

        final Context context = new InitialContext(jndiProperties);

        // Lookup the remote EJB using its JNDI name
        // The JNDI name typically follows the pattern:
        // "ejb:EAR_NAME/MODULE_NAME/DISTINCT_NAME/BEAN_NAME!FULLY_QUALIFIED_REMOTE_INTERFACE_NAME"
        // For a simple standalone EJB, it might be:
        // "ejb:/YOUR_EJB_MODULE_NAME/YOUR_EJB_CLASS_NAME!YOUR_REMOTE_INTERFACE_NAME"
        RemoteCalculator remoteEJB = (RemoteCalculator) context.lookup("ejb:/your-app/YourEJB!com.example.YourRemoteInterface");

        // Invoke methods on the remote EJB
        int result = remoteEJB.add(1,2);
        System.out.println("EJB call result: " + result);

        context.close();
    }
}
