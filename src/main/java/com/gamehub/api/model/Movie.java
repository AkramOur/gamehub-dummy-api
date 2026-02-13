package com.gamehub.api.model;

public record Movie(long id, String name, String preview, MovieData data) {

  public record MovieData(Video max, Video _480) {}

  public record Video(String url) {}
}
