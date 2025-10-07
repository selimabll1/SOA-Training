package webservices;
import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/ue")
public class UEResources {
    static UniteEnseignementBusiness helper = new UniteEnseignementBusiness();//SAME INSTANCE IN ALL METHODS

    @Path("/liste")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response liste() {
        return Response.status(200).entity(
                helper.getListeUE()
        ).build();
    }

    @Path("/ajout")
    //if we delete this it wont be a problem bc there is only 1 post 1 get , if more you have to add the paths like this
    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.APPLICATION_JSON)
    public Response ajout(UniteEnseignement ue) {
        if (helper.addUniteEnseignement(ue)) {
            return Response.status(201).entity("added succesfully").build();
        } else {
            return Response.status(208).entity("already exist").build(); //208 pour dire que data deja existe a un client
        }


    }

    @Path("/delete/{code}")
    @DELETE
    @Produces(MediaType.TEXT_PLAIN)
    public Response DeleteUE(@PathParam("code") int code) {
        if(this.helper.deleteUniteEnseignement(code)) {
            return Response.status(200).entity("deleted succesfully").build();

        } return Response.status(404).build(); //OU 208 "deja supprimé"
    }

    @Path("/search")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response search(@QueryParam(value = "s") int semestre){ //path: product/1 et query string:prod ? ID=1 , categ="ee" donc s=...

        return Response.status(200).entity(this.helper.getUEBySemestre(semestre)).build();

    }

}
