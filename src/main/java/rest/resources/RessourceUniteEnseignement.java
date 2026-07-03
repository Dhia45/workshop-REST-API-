package rest.resources;

import entities.Unite_Enseignement;
import services.UniteEnseignementService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Ressource REST pour Unite_Enseignement
 * URL de base : /rest/UE
 */
@Path("/UE")
public class RessourceUniteEnseignement {

    private final UniteEnseignementService service = new UniteEnseignementService();

    // ----------------------------------------------------------------
    // 1) POST /UE  — Créer une nouvelle UE (entrée XML, sortie vide)
    // ----------------------------------------------------------------
    @POST
    @Consumes(MediaType.APPLICATION_XML)
    public Response creerUE(Unite_Enseignement ue) {
        boolean cree = service.creerUE(ue);
        if (cree) {
            return Response.status(Response.Status.CREATED).build(); // 201
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 2) GET /UE  — Récupérer toutes les UE (sortie JSON)
    // ----------------------------------------------------------------
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllUE() {
        List<Unite_Enseignement> liste = service.getAllUE();
        return Response.ok(liste).build(); // 200
    }

    // ----------------------------------------------------------------
    // 3) GET /UE/semestre/{semestre}  — UE d'un semestre spécifique
    // ----------------------------------------------------------------
    @GET
    @Path("/semestre/{semestre}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUEParSemestre(@PathParam("semestre") int semestre) {
        List<Unite_Enseignement> liste = service.getUEParSemestre(semestre);
        return Response.ok(liste).build(); // 200
    }

    // ----------------------------------------------------------------
    // 4) DELETE /UE/{code}  — Supprimer une UE par code
    // ----------------------------------------------------------------
    @DELETE
    @Path("/{code}")
    public Response supprimerUE(@PathParam("code") int code) {
        boolean supprime = service.supprimerUE(code);
        if (supprime) {
            return Response.ok().build(); // 200
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 5) PUT /UE/{code}  — Modifier une UE
    // ----------------------------------------------------------------
    @PUT
    @Path("/{code}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response modifierUE(@PathParam("code") int code, Unite_Enseignement ue) {
        boolean modifie = service.modifierUE(code, ue);
        if (modifie) {
            return Response.ok(ue).build(); // 200
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }

    // ----------------------------------------------------------------
    // 6) GET /UE/{code}  — Récupérer une UE par son code
    // ----------------------------------------------------------------
    @GET
    @Path("/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUEParCode(@PathParam("code") int code) {
        Unite_Enseignement ue = service.trouverParCode(code);
        if (ue != null) {
            return Response.ok(ue).build(); // 200
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // 404
        }
    }
}
