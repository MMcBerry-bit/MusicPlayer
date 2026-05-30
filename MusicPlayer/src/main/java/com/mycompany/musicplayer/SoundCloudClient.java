package com.mycompany.musicplayer;

import com.google.gson.*;
import okhttp3.*;
import java.util.ArrayList;
import java.util.List;

public class SoundCloudClient {

    private final OkHttpClient http = new OkHttpClient();

    public List<Track> searchTracks(String query) throws Exception {
        List<Track> results = new ArrayList<>();

        String url = "https://api.deezer.com/search?q="
                + query.replace(" ", "+")
                + "&limit=20";

        Request request = new Request.Builder().url(url).build();
        Response response = http.newCall(request).execute();
        String body = response.body().string();

        JsonObject json = JsonParser.parseString(body).getAsJsonObject();
        JsonArray tracks = json.getAsJsonArray("data");

        for (JsonElement element : tracks) {
            JsonObject t = element.getAsJsonObject();

            String title      = t.get("title").getAsString();
            String artist     = t.getAsJsonObject("artist")
                                 .get("name").getAsString();
            String streamUrl  = t.get("preview").getAsString();
            String artworkUrl = t.getAsJsonObject("album")
                                 .get("cover_medium").getAsString();
            int duration      = t.get("duration").getAsInt() * 1000;

            // Skip tracks with no preview
            if (streamUrl == null || streamUrl.isEmpty()) continue;

            results.add(new Track(title, artist, streamUrl, artworkUrl, duration));
        }

        return results;
    }
}