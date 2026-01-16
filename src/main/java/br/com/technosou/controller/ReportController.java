package br.com.technosou.controller;

import br.com.technosou.service.ReportService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Date;

@Path("/api/opportunity")
public class ReportController {

    @Inject
    ReportService reportService;

    @GET
    @Path("/report")
    @RolesAllowed({"manager","user"})
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response getProposalDetailsById() {

        try {

            var resultado = reportService.generateCSVOpportunityReport();
            System.out.println("========================================");
            System.out.println("MINHA RESPOSTA SERÁ: " + resultado);
            System.out.println("========================================");


            return Response.ok(
                            reportService.generateCSVOpportunityReport(),
                            MediaType.APPLICATION_OCTET_STREAM
                    )
                    .header("content-disposition", "attachment; filename=" + new Date() + "--oportunidades-venda.csv")
                    .build();

        } catch (WebApplicationException e) {
            return Response.status(e.getResponse().getStatus()).entity(e.getMessage()).build();
        } catch (Exception errorException) {
            return Response.serverError().entity(errorException.getMessage()).build();
        }
    }

    @GET
    @Path("/data")
    @RolesAllowed({"manager","user"})
    public Response generateOppotunitiesData() {

        try {

            var resultado = reportService.getOpportunitiesData();
            System.out.println("========================================");
            System.out.println("MINHA RESPOSTA SERÁ: " + resultado);
            System.out.println("========================================");

            return Response.ok(
                            reportService.getOpportunitiesData(),
                            MediaType.APPLICATION_JSON
                    ).build();

        } catch (ServerErrorException errorException) {

            return Response.serverError().build();
        }
    }
}
