package com.gamehub.api.controller;

import com.gamehub.api.dto.PageResponse;
import com.gamehub.api.model.Platform;
import com.gamehub.api.service.DummyDataService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PlatformController {
  private final DummyDataService data;

  public PlatformController(DummyDataService data) {
    this.data = data;
  }

  @GetMapping("/platforms")
  public PageResponse<Platform> platforms() {
    var list = data.platforms();
    return new PageResponse<>(list.size(), null, null, list);
  }
}
