package com.example.resource;

import com.example.model.Product;
import com.example.dto.ProductDto;
import com.example.service.ProductService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;
import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    private static final Logger LOG = Logger.getLogger(ProductResource.class);

    @Inject
    ProductService service;

    @PUT
    @Path("/{id}")
    public Response save(@PathParam("id") String id, ProductDto product) throws Exception {
        LOG.infof("Appel PUT /products/%s - Sauvegarde du produit", id);
        ProductDto savedProduct = service.save(id, product);
        return Response.ok(savedProduct).build();
    }

    @POST
    public Response create(ProductDto product) throws Exception {
        LOG.info("Appel POST /products - Création d'un nouveau produit");
        ProductDto createdProduct = service.create(product);
        return Response.status(Response.Status.CREATED).entity(createdProduct).build();
    }

    @GET
    @Path("/{id}")
    public Response get(@PathParam("id") String id) throws Exception {
        LOG.infof("Appel GET /products/%s - Récupération du produit", id);
        ProductDto product = service.findById(id);
        return Response.ok(product).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") String id) throws Exception {
        LOG.infof("Appel DELETE /products/%s - Suppression du produit", id);
        String result = service.delete(id);
        return Response.ok(result).build();
    }

    @GET
    public Response getAll() throws Exception {
        LOG.info("Appel GET /products - Récupération de tous les produits");
        List<ProductDto> products = service.getAllProducts();
        return Response.ok(products).build();
    }

    @GET
    @Path("/search")
    public Response search(@QueryParam("q") String keyword) throws Exception {
        LOG.infof("Appel GET /products/search?q=%s - Recherche de produits", keyword);
        List<ProductDto> products = service.search(keyword);
        return Response.ok(products).build();
    }
}
