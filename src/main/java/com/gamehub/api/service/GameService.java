package com.gamehub.api.service;

import com.gamehub.api.dto.PageResponse;
import com.gamehub.api.model.Game;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.*;

@Service
public class GameService {

  private final DummyDataService data;

  public GameService(DummyDataService data) {
    this.data = data;
  }

  public PageResponse<Game> listGames(
      String baseUrl,
      Integer page,
      Integer pageSize,
      String search,
      String ordering,
      String genres,     // slug(s) comma separated
      String platforms   // slug(s) comma separated
  ) {
    int p = (page == null || page < 1) ? 1 : page;
    int ps = (pageSize == null || pageSize < 1) ? 10 : Math.min(pageSize, 50);

    List<Game> filtered = data.games().stream()
        .filter(g -> matchesSearch(g, search))
        .filter(g -> matchesGenres(g, genres))
        .filter(g -> matchesPlatforms(g, platforms))
        .sorted(orderComparator(ordering))
        .toList();

    int count = filtered.size();
    int from = Math.min((p - 1) * ps, count);
    int to = Math.min(from + ps, count);

    List<Game> slice = filtered.subList(from, to);

    String next = (to < count) ? buildPageLink(baseUrl, p + 1, ps, search, ordering, genres, platforms) : null;
    String prev = (p > 1) ? buildPageLink(baseUrl, p - 1, ps, search, ordering, genres, platforms) : null;

    return new PageResponse<>(count, next, prev, slice);
  }

    public Optional<Game> getGame(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }

        // Try treating id as a long first
        OptionalLong lid = tryParseLong(id);
        if (lid.isPresent()) {
            long value = lid.getAsLong();
            return data.games().stream()
                    .filter(g -> g.id() == value)
                    .findFirst();
        }

        // Otherwise treat it as a slug
        return data.games().stream()
                .filter(g -> id.equals(g.slug()))
                .findFirst();
    }

    private static OptionalLong tryParseLong(String s) {
        try {
            // If you *don't* want negative ids, add: if (s.startsWith("-")) return OptionalLong.empty();
            return OptionalLong.of(Long.parseLong(s.trim()));
        } catch (NumberFormatException e) {
            return OptionalLong.empty();
        }
    }

  private boolean matchesSearch(Game g, String search) {
    if (search == null || search.isBlank()) return true;
    String s = search.toLowerCase(Locale.ROOT).trim();
    return g.name().toLowerCase(Locale.ROOT).contains(s)
        || g.slug().toLowerCase(Locale.ROOT).contains(s);
  }

  private boolean matchesGenres(Game g, String genreSlugsCsv) {
    if (genreSlugsCsv == null || genreSlugsCsv.isBlank()) return true;
    Set<Long> wanted = csvToSet(genreSlugsCsv);
    return g.genres().stream().anyMatch(gg -> wanted.contains(gg.id()));
  }

  private boolean matchesPlatforms(Game g, String platformSlugsCsv) {
    if (platformSlugsCsv == null || platformSlugsCsv.isBlank()) return true;
    Set<Long> wanted = csvToSet(platformSlugsCsv);
    return g.parentPlatforms().stream().anyMatch(pp -> wanted.contains(pp.platform().id()));
  }

  private Set<Long> csvToSet(String csv) {
    return Arrays.stream(csv.split(","))
        .map(String::trim)
        .filter(s -> !s.isEmpty())
        .map(Long::valueOf)
        .collect(java.util.stream.Collectors.toSet());
  }

  private Comparator<Game> orderComparator(String ordering) {
    // RAWG-style: ordering=rating, -rating, name, -name, released, -released, metacritic, -metacritic
    String ord = (ordering == null || ordering .isBlank()) ? "-rating" : ordering.trim();
    boolean desc = ord.startsWith("-");
    String key = desc ? ord.substring(1) : ord;

    Comparator<Game> c = switch (key) {
      case "name" -> Comparator.comparing(Game::name, String.CASE_INSENSITIVE_ORDER);
      case "released" -> Comparator.comparing(Game::released, Comparator.nullsLast(Comparator.naturalOrder()));
      case "metacritic" -> Comparator.comparing(Game::metacritic, Comparator.nullsLast(Comparator.naturalOrder()));
      case "rating" -> Comparator.comparing(Game::rating, Comparator.nullsLast(Comparator.naturalOrder()));
      default -> Comparator.comparing(Game::rating, Comparator.nullsLast(Comparator.naturalOrder()));
    };

    return desc ? c.reversed() : c;
  }

  private String buildPageLink(String baseUrl, int page, int pageSize, String search, String ordering, String genres, String platforms) {
    UriComponentsBuilder b = UriComponentsBuilder.fromHttpUrl(baseUrl)
        .queryParam("page", page)
        .queryParam("page_size", pageSize);

    if (search != null && !search.isBlank()) b.queryParam("search", search);
    if (ordering != null && !ordering.isBlank()) b.queryParam("ordering", ordering);
    if (genres != null && !genres.isBlank()) b.queryParam("genres", genres);
    if (platforms != null && !platforms.isBlank()) b.queryParam("platforms", platforms);

    return b.toUriString();
  }
}
