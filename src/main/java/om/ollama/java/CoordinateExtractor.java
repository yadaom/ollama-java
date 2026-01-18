package om.ollama.java;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

public class CoordinateExtractor {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String parse(String json) throws IOException {
        JSONArray jsonArray = new JSONArray(json);

        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            String lat = jsonObject.getString("lat");
            String lon = jsonObject.getString("lon");
            return "Longitude: " + lat + ". Latitude: " + lat;
        }
        return "N/A";
    }
}

// Define a class to hold the place data
class Places {
    private int place_id;
    private String licence;
    private String osm_type;
    private int osm_id;
    private double lat;
    private double lon;

    public int getPlace_id() {
        return place_id;
    }

    public String getLicence() {
        return licence;
    }

    public String getOsm_type() {
        return osm_type;
    }

    public int getOsm_id() {
        return osm_id;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    // Getters and setters for each field
}
