package com.example.mydropwizardapp;

import com.codahale.metrics.annotation.Timed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

// @Path - base URL prefix
@Path("/sellers")
@Produces(MediaType.APPLICATION_JSON)
public class SellerResource {

    private final SellerDAO sellerDAO;
    //dependency injection
    public SellerResource(SellerDAO sellerDAO) {
        this.sellerDAO = sellerDAO;
    }

    // Adds a new seller.
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Timed // for measuring execution time
    public Response createSeller(Seller newSeller) {
        try {
            Seller createdSeller = sellerDAO.create(newSeller);
            return Response.status(Response.Status.CREATED).entity(createdSeller).build();
        } catch (IOException e) {
            return Response.serverError().entity("Error writing to file: " + e.getMessage()).build();
        }
    }

    // Retrieves all sellers.
    @GET
    @Timed
    public List<Seller> getAllSellers() {
        return sellerDAO.findAll();
    }

    // Retrieves a single seller by ID.
    @GET
    @Path("/{id}")
    @Timed
    public Response getSellerById(@PathParam("id") String id) {
        Optional<Seller> seller = sellerDAO.findById(id);
        if (seller.isPresent()) {
            return Response.ok(seller.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // Updates an existing seller.
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Timed
    public Response updateSeller(@PathParam("id") String id, Seller updatedSeller) {
        try {
            Optional<Seller> seller = sellerDAO.update(id, updatedSeller);
            if (seller.isPresent()) {
                return Response.ok(seller.get()).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
        } catch (IOException e) {
            return Response.serverError().entity("Error writing to file: " + e.getMessage()).build();
        }
    }

    // Deletes a seller by ID.
    @DELETE
    @Path("/{id}")
    @Timed
    public Response deleteSeller(@PathParam("id") String id) {
        try {
            boolean isDeleted = sellerDAO.delete(id);
            if (isDeleted) {

                return Response.status(Response.Status.NO_CONTENT).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
        } catch (IOException e) {
            return Response.serverError().entity("Error writing to file: " + e.getMessage()).build();
        }
    }
}