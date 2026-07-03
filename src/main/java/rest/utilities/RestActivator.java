package rest.utilities;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/**
 * Active le contexte JAX-RS.
 * L'URL de base de l'API sera : http://localhost:8080/atelier-rest/rest/
 */
@ApplicationPath("rest")
public class RestActivator extends Application {
}
