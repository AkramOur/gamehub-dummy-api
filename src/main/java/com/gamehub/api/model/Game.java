package com.gamehub.api.model;

import java.time.LocalDate;
import java.util.List;

public record Game(
    long id,
    String name,
    String slug,
    String backgroundImage,
    Double rating,
    Integer ratingTop,
    Integer ratingsCount,
    Integer metacritic,
    Integer playtime,
    LocalDate released,
    String descriptionRaw,
    List<Genre> genres,
    List<ParentPlatform> parentPlatforms,
    List<Publisher> publishers
) {}
