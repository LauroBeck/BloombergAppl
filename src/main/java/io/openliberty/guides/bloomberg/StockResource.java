package io.openliberty.guides.bloomberg;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.ArrayList;
import java.util.List;

// Bloomberg API Imports (Requires blpapi.jar)
// import com.bloomberglp.blpapi.*; 

@Path("/stocks")
public class StockResource {

    @GET
    @Path("/{ticker}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStock(@PathParam("ticker") String ticker, @Context UriInfo uriInfo) {
        
        /* * BLOOMBERG CONNECTION LOGIC
         * In a real environment, you would initialize this in a Provider or Singleton
         */
        
        // SessionOptions sessionOptions = new SessionOptions();
        // sessionOptions.setServerHost("localhost"); 
        // sessionOptions.setServerPort(8194); 
        // Session session = new Session(sessionOptions);
        // session.start();
        // session.openService("//blp/refdata");
        
        // For now, we continue using the Mock price to keep the server running
        String price = "185.20"; 
        
        List<Link> links = new ArrayList<>();
        
        // HATEOAS: Self Link
        links.add(Link.fromUriBuilder(uriInfo.getAbsolutePathBuilder())
                      .rel("self")
                      .build());
        
        // HATEOAS: Link to Bloomberg History (Dynamic)
        links.add(Link.fromUri(uriInfo.getBaseUriBuilder()
                .path(StockResource.class)
                .path(ticker)
                .path("history").build())
                .rel("history").build());

        return Response.ok(new StockData(ticker, price, links)).build();
    }

    @GET
    @Path("/{ticker}/history")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getHistory(@PathParam("ticker") String ticker) {
        // This simulates a Bloomberg 'BDH' (Historical Data) call
        String history = "2026-04-01: 180.00, 2026-03-31: 178.50";
        return Response.ok("{\"ticker\":\"" + ticker + "\", \"source\":\"Bloomberg BDH\", \"history\":\"" + history + "\"}").build();
    }
}

class StockData {
    public String ticker;
    public String price;
    public List<Link> links;
    public StockData(String t, String p, List<Link> l) {
        this.ticker = t; this.price = p; this.links = l;
    }
}
