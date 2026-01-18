package om.ollama.java;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.jboss.logging.Logger;

@Path("/ai-services")
public class AIServiceAPIs {

    @Inject
    Logger logger;
    @Inject
    Assistant assistant;
    @Inject
    PoetService poetService;
    @Inject
    SummarizationService summarizationService;
    @Inject
    WeatherService weatherService;

    @Path("/poet")
    @GET
    public String poet(@QueryParam("lines") int lines, @QueryParam("topic") String topic) {
        return poetService.writeAPoem(topic, lines);
    }

    @Path("/summarize")
    @POST
    public String summarize(String text) {
        return summarizationService.summarize(text);
    }

    @Path("/cooridnates")
    @GET
    public String coordinates(@QueryParam("city") String city) {
        try {
            return weatherService.getCoordinates(city);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return "Error: " + e.getMessage();
        }


    }
}
