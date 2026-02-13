package com.gamehub.api.controller;

import com.gamehub.api.dto.PageResponse;
import com.gamehub.api.model.Store;
import com.gamehub.api.service.DummyDataService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StoreController {
  private final DummyDataService data;

  public StoreController(DummyDataService data) {
    this.data = data;
  }

  @GetMapping("/stores")
  public PageResponse<Store> stores() {
    var list = data.stores();
    return new PageResponse<>(list.size(), null, null, list);
  }
}
