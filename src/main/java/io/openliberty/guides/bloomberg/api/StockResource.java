package io.openliberty.guides.bloomberg.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

@Path("/stocks")
public class StockResource {
    @Context
    UriInfo uriInfo;

    @GET
    @Path("/{ticker}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStock(@PathParam("ticker") String ticker) {
        String json = "{\"ticker\":\"" + ticker + "\", \"price\": 255.92, \"_links\": {" +
            "\"self\": {\"href\":\"" + uriInfo.getRequestUri() + "\"}," +
            "\"history\": {\"href\":\"" + uriInfo.getRequestUri() + "/history\"}," +
            "\"dividends\": {\"href\":\"" + uriInfo.getRequestUri() + "/dividends\"}," +
            "\"competitors\": {\"href\":\"" + uriInfo.getRequestUri() + "/competitors\"}" +
            "}}";
        return Response.ok(json).build();
    }

    @GET
    @Path("/{ticker}/history")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getHistory(@PathParam("ticker") String ticker) {
        return Response.ok("{\"ticker\":\"" + ticker + "\", \"source\":\"Bloomberg BDH\", \"history\":\"2026-04-01: 180.00, 2026-03-31: 178.50\"}").build();
    }

    @GET
    @Path("/{ticker}/dividends")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDividends(@PathParam("ticker") String ticker) {
        return Response.ok("{\"ticker\":\"" + ticker + "\", \"yield\": \"0.45%\", \"last_div\": \"0.25 USD\"}").build();
    }

    @GET
    @Path("/{ticker}/competitors")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCompetitors(@PathParam("ticker") String ticker) {
        return Response.ok("{\"ticker\":\"" + ticker + "\", \"peers\": [\"MSFT\", \"GOOGL\", \"AMZN\"]}").build();
    }
}
