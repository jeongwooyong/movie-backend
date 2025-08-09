package com.example.project.moviecontroller;

import com.example.project.movieservice.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.net.URISyntaxException;

@Controller
@RequestMapping("/api/movie")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping(value = "/popular", produces = "application/json; charset=UTF-8")
    @ResponseBody
    public String PopularMovie() throws URISyntaxException, IOException, InterruptedException {
        return movieService.PopularMovieSelect();
    }

    @GetMapping(value = "/{id}", produces = "application/json; charset=UTF-8")
    @ResponseBody
    public String MovieDeatil(@PathVariable Long id) throws IOException, URISyntaxException, InterruptedException {
        return movieService.MovieDetail(id);
    }
}
