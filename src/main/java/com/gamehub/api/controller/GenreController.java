package com.gamehub.api.controller;

import com.gamehub.api.dto.PageResponse;
import com.gamehub.api.model.Genre;
import com.gamehub.api.service.DummyDataService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GenreController {
  private final DummyDataService data;

  public GenreController(DummyDataService data) {
    this.data = data;
  }

  @GetMapping("/genres")
  public PageResponse<Genre> genres() {
    var list = data.genres();
    return new PageResponse<>(list.size(), null, null, list);
  }
}
