package com.gamehub.api.controller;

import com.gamehub.api.dto.PageResponse;
import com.gamehub.api.model.Publisher;
import com.gamehub.api.service.DummyDataService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PublisherController {
  private final DummyDataService data;

  public PublisherController(DummyDataService data) {
    this.data = data;
  }

  @GetMapping("/publishers")
  public PageResponse<Publisher> publishers() {
    var list = data.publishers();
    return new PageResponse<>(list.size(), null, null, list);
  }
}
