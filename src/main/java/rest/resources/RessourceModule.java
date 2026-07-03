package rest.resources;

import entities.Module;
import services.ModuleService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Ressource REST pour Module
 * URL de base : /rest/modules
 */
@Path("/modules")
public class RessourceModule {

    private final ModuleService service = new ModuleService();

    // ----------------------------------------------------------------
    // 1) POST /modules  — Créer un nouveau module (JSON)
    // ----------------------------------------------------------------
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response creerModule(Module module) {
        boolean cree = service.creerModule(module);
        if (cree) {
            return Response.status(Response.Status.CREATED).entity(module).build(); // 201
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 2) GET /modules  — Récupérer tous les modules (JSON)
    // ----------------------------------------------------------------
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllModules() {
        List<Module> liste = service.getAllModules();
        return Response.ok(liste).build(); // 200
    }

    // ----------------------------------------------------------------
    // 3) GET /modules/{matricule}  — Récupérer un module par matricule
    // ----------------------------------------------------------------
    @GET
    @Path("/{matricule}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModuleParMatricule(@PathParam("matricule") String matricule) {
        Module module = service.trouverParMatricule(matricule);
        if (module != null) {
            return Response.ok(module).build(); // 200
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 4) DELETE /modules/{matricule}  — Supprimer un module
    // ----------------------------------------------------------------
    @DELETE
    @Path("/{matricule}")
    public Response supprimerModule(@PathParam("matricule") String matricule) {
        boolean supprime = service.supprimerModule(matricule);
        if (supprime) {
            return Response.ok().build(); // 200
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 5) PUT /modules/{matricule}  — Modifier un module
    // ----------------------------------------------------------------
    @PUT
    @Path("/{matricule}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response modifierModule(@PathParam("matricule") String matricule, Module module) {
        boolean modifie = service.modifierModule(matricule, module);
        if (modifie) {
            return Response.ok(module).build(); // 200
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 6) GET /modules/UE?codeUE=1  — Modules d'une UE spécifique
    // ----------------------------------------------------------------
    @GET
    @Path("/UE")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModulesParUE(@QueryParam("codeUE") int codeUE) {
        List<Module> liste = service.getModulesParUE(codeUE);
        if (liste.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
        return Response.ok(liste).build(); // 200
    }
}
