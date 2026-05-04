/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.services;

import com.example.PersistenceManager;
import com.example.models.Competitor;
import com.example.models.CompetitorDTO;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.ws.rs.GET;
import javax.ws.rs.OPTIONS;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.json.simple.JSONObject;
import com.example.models.Producto;
import javax.ws.rs.PathParam;
import javax.persistence.TypedQuery;

/**
 *
 * @author Mauricio
 */
@Path("/competitors")
@Produces(MediaType.APPLICATION_JSON)
public class CompetitorService {

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response createCompetitor(CompetitorDTO competitor) {
        EntityManager entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        Competitor c = new Competitor();
        JSONObject rta = new JSONObject();
        c.setAddress(competitor.getAddress());
        c.setAge(competitor.getAge());
        c.setCellphone(competitor.getCellphone());
        c.setCity(competitor.getCity());
        c.setCountry(competitor.getCountry());
        c.setName(competitor.getName());
        c.setSurname(competitor.getSurname());
        c.setTelephone(competitor.getTelephone());

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(c);
            entityManager.getTransaction().commit();
            rta.put("competitor_id", c.getId());
        } catch (Throwable t) {
            t.printStackTrace();
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
        } finally {
            entityManager.clear();
            entityManager.close();
        }
        return Response.status(200).header("Access-Control-Allow-Origin", "*").entity(rta.toJSONString()).build();
    }

    @POST
    @Path("/vehicle")
    @Produces(MediaType.APPLICATION_JSON)
    public Response createCompetitorWithVehicle(CompetitorDTO competitor) {
        EntityManager entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        Competitor c = new Competitor();
        JSONObject rta = new JSONObject();
        c.setAddress(competitor.getAddress());
        c.setAge(competitor.getAge());
        c.setCellphone(competitor.getCellphone());
        c.setCity(competitor.getCity());
        c.setCountry(competitor.getCountry());
        c.setName(competitor.getName());
        c.setSurname(competitor.getSurname());
        c.setTelephone(competitor.getTelephone());
        c.setVehicle(competitor.getVehicle());

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(c);
            entityManager.getTransaction().commit();
            rta.put("competitor_id", c.getId());
        } catch (Throwable t) {
            t.printStackTrace();
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
        } finally {
            entityManager.clear();
            entityManager.close();
        }
        return Response.status(200).header("Access-Control-Allow-Origin", "*").entity(rta.toJSONString()).build();
    }

        @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        EntityManager entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        Query q = entityManager.createQuery("select u from Competitor u order by u.surname ASC");
        List<Competitor> competitors = q.getResultList();
        entityManager.close();
        return Response.status(200).header("Access-Control-Allow-Origin", "*").entity(competitors).build();
    }

    @GET
    @Path("{name}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCompetitorsByName(@javax.ws.rs.PathParam("name") String name) {
        EntityManager entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        javax.persistence.TypedQuery<Competitor> query = (javax.persistence.TypedQuery<Competitor>)
                entityManager.createQuery("SELECT c FROM Competitor c WHERE c.name = :name");
        List<Competitor> competitors = query.setParameter("name", name).getResultList();
        entityManager.close();
        return Response.status(200).header("Access-Control-Allow-Origin", "*").entity(competitors).build();
    }

    // Ver todos los productos
    @GET
    @Path("/productos")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllProductos() {
        EntityManager entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        Query q = entityManager.createQuery("SELECT c.producto FROM Competitor c");
        List<Producto> productos = q.getResultList();
        entityManager.close();
        return Response.status(200).header("Access-Control-Allow-Origin", "*").entity(productos).build();
    }

    // Competidores que empiezan por 'A'
    @GET
    @Path("/startWithA")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCompetitorsStartingWithA() {
        EntityManager entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        Query q = entityManager.createQuery("SELECT c.name FROM Competitor c WHERE c.name LIKE 'A%'");
        List<String> names = q.getResultList();
        entityManager.close();
        return Response.status(200).header("Access-Control-Allow-Origin", "*").entity(names).build();
    }


    @OPTIONS
    public Response cors(@javax.ws.rs.core.Context HttpHeaders requestHeaders) {
        return Response.status(200).header("Access-Control-Allow-Origin", "*")
                .header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
                .header("Access-Control-Allow-Headers", "AUTHORIZATION, content-type, accept").build();
    }
}
