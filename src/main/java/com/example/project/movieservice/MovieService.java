package com.example.project.movieservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final String apiurl = "https://api.themoviedb.org/3";
    private final String apiToken = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI1ZDk3ZmFjZTg4YThmNjMyYjkzMDY3ODNiZDI3ZjE0ZiIsIm5iZiI6MTc1NDMwMzMwOC4xNTIsInN1YiI6IjY4OTA4YjRjODU5OTc0NjcwYjdjZjlkZiIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.mwwKoAeIe2iVWH7IpnadwN_W3FXEhY0YtTyQ5c1TKxg";
    public String PopularMovieSelect() throws URISyntaxException, IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(apiurl+"/movie/popular"))
                .header("Content-Type", "application/json")
                .setHeader("Authorization","Bearer "+apiToken)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public String MovieDetail(Long id) throws IOException, InterruptedException, URISyntaxException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(apiurl+"/movie/"+id))
                .header("Content-Type", "application/json")
                .setHeader("Authorization","Bearer "+apiToken)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
        System.out.println("response.body() = " + response.body());
        return response.body();

    }
}
