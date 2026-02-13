package com.gamehub.api.controller;

import com.gamehub.api.dto.PageResponse;
import com.gamehub.api.model.Game;
import com.gamehub.api.model.Movie;
import com.gamehub.api.model.Screenshot;
import com.gamehub.api.service.DummyDataService;
import com.gamehub.api.service.GameService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GameController {

  private final GameService gameService;
  private final DummyDataService data;

  public GameController(GameService gameService, DummyDataService data) {
    this.gameService = gameService;
    this.data = data;
  }

  // Similar to RAWG:
  // /games?page=1&page_size=10&search=...&ordering=-rating&genres=action&platforms=pc
  @GetMapping("/games")
  public PageResponse<Game> listGames(
      HttpServletRequest request,
      @RequestParam(value = "page", required = false) Integer page,
      @RequestParam(value = "page_size", required = false) Integer pageSize,
      @RequestParam(value = "search", required = false) String search,
      @RequestParam(value = "ordering", required = false) String ordering,
      @RequestParam(value = "genres", required = false) String genres,
      @RequestParam(value = "platforms", required = false) String platforms
  ) {
    String baseUrl = request.getRequestURL().toString();
    return gameService.listGames(baseUrl, page, pageSize, search, ordering, genres, platforms);
  }

  @GetMapping("/games/{id}")
  public ResponseEntity<Game> getGame(@PathVariable("id") String id) {
    return gameService.getGame(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  // RAWG-like: /games/{id}/screenshots
  @GetMapping("/games/{id}/screenshots")
  public PageResponse<Screenshot> screenshots(@PathVariable long id) {
    var list = data.screenshotsFor(id);
    return new PageResponse<>(list.size(), null, null, list);
  }

  // RAWG-like: /games/{id}/movies (trailers)
  @GetMapping("/games/{id}/movies")
  public PageResponse<Movie> movies(@PathVariable long id) {
    var list = data.moviesFor(id);
    return new PageResponse<>(list.size(), null, null, list);
  }
}
