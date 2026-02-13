package com.gamehub.api.service;

import com.gamehub.api.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DummyDataService {

  private final List<Genre> genres;
  private final List<Platform> platforms;
  private final List<Publisher> publishers;
  private final List<Store> stores;
  private final List<Game> games;

  public DummyDataService() {
      this.genres = List.of(
              new Genre(1, "Action", "action",
                      "https://picsum.photos/seed/genre-action/1200/800"),
              new Genre(2, "RPG", "role-playing-games-rpg",
                      "https://picsum.photos/seed/genre-rpg/1200/800"),
              new Genre(3, "Shooter", "shooter",
                      "https://picsum.photos/seed/genre-shooter/1200/800"),
              new Genre(4, "Indie", "indie",
                      "https://picsum.photos/seed/genre-indie/1200/800"),
              new Genre(5, "Adventure", "adventure",
                      "https://picsum.photos/seed/genre-adventure/1200/800"),
              new Genre(6, "Strategy", "strategy",
                      "https://picsum.photos/seed/genre-strategy/1200/800"),
              new Genre(7, "Racing", "racing",
                      "https://picsum.photos/seed/genre-racing/1200/800"),
              new Genre(8, "Simulation", "simulation",
                      "https://picsum.photos/seed/genre-simulation/1200/800"),
              new Genre(9, "Sports", "sports",
                      "https://picsum.photos/seed/genre-sports/1200/800"),
              new Genre(10, "Puzzle", "puzzle",
                      "https://picsum.photos/seed/genre-puzzle/1200/800")
      );

    this.platforms = List.of(
        new Platform(1, "PC", "pc"),
        new Platform(2, "PlayStation 5", "playstation"),
        new Platform(3, "Xbox Series S/X", "xbox"),
        new Platform(4, "Nintendo Switch", "nintendo"),
        new Platform(5, "iOS", "ios"),
        new Platform(6, "Android", "android")
    );

    this.publishers = List.of(
        new Publisher(1, "Valve", "valve"),
        new Publisher(2, "CD PROJEKT", "cd-projekt"),
        new Publisher(3, "Ubisoft", "ubisoft"),
        new Publisher(4, "FromSoftware", "fromsoftware"),
        new Publisher(5, "EA", "electronic-arts"),
        new Publisher(6, "Sony Interactive Entertainment", "sie"),
        new Publisher(7, "Nintendo", "nintendo"),
        new Publisher(8, "Rockstar Games", "rockstar-games")
    );

    this.stores = List.of(
        new Store(1, "Steam", "steam", "store.steampowered.com"),
        new Store(2, "Epic Games", "epic-games", "store.epicgames.com"),
        new Store(3, "PlayStation Store", "playstation-store", "store.playstation.com"),
        new Store(4, "Xbox Store", "xbox-store", "www.xbox.com"),
        new Store(5, "Nintendo eShop", "nintendo-eshop", "www.nintendo.com")
    );

    this.games = generateGames(80);
  }

  private List<Game> generateGames(int count) {
    // deterministic output each run
    Random r = new Random(42);

    String[] nameA = {
        "Eternal", "Neon", "Shadow", "Crimson", "Iron", "Solar", "Quantum", "Mystic",
        "Abyss", "Skybound", "Crystal", "Omega", "Nova", "Phantom", "Arcane", "Wicked",
        "Titan", "Mirage", "Celestial", "Vortex"
    };

    String[] nameB = {
        "Odyssey", "Requiem", "Legends", "Frontier", "Chronicles", "Protocol", "Reborn",
        "Rift", "Sanctuary", "Arena", "Expedition", "Ascension", "Horizon", "Drift",
        "Citadel", "Dawn", "Eclipse", "Siege", "Catalyst", "Run"
    };

    List<Game> out = new ArrayList<>();
    for (int i = 0; i < count; i++) {
      long id = 3000 + i; // looks close-ish to RAWG ids

      String name = nameA[i % nameA.length] + " " + nameB[(i * 3) % nameB.length];
      String slug = toSlug(name) + "-" + id;

      int genreCount = 1 + r.nextInt(3);
      List<Genre> g = pickDistinct(genres, genreCount, r);

      int platformCount = 1 + r.nextInt(3);
      List<ParentPlatform> pp = pickDistinct(platforms, platformCount, r).stream()
          .map(ParentPlatform::new)
          .collect(Collectors.toList());

      int publisherCount = 1 + r.nextInt(2);
      List<Publisher> pub = pickDistinct(publishers, publisherCount, r);

      LocalDate released = LocalDate.of(2008 + r.nextInt(18), 1 + r.nextInt(12), 1 + r.nextInt(28));
      double rating = Math.round((2.6 + r.nextDouble() * 2.3) * 100.0) / 100.0; // 2.6 - 4.9
      int ratingTop = 5;
      int ratingsCount = 50 + r.nextInt(20000);
      int metacritic = 40 + r.nextInt(60);
      int playtime = 2 + r.nextInt(80);

      String background = "https://picsum.photos/seed/gamehub-" + id + "/1200/800";
      String description = "This is dummy data for " + name + ". "
          + "Use it to develop your frontend without relying on RAWG. "
          + "Genres: " + g.stream().map(Genre::name).collect(Collectors.joining(", ")) + ".";

      out.add(new Game(
          id, name, slug, background,
          rating, ratingTop, ratingsCount, metacritic, playtime,
          released, description,
          g, pp, pub
      ));
    }

    // add a few well-known-style games for nicer search results
    out.add(new Game(
        3498, "Grand Theft Auto V", "grand-theft-auto-v",
        "https://picsum.photos/seed/gta/1200/800",
        4.47, 5, 6500, 97, 35,
        LocalDate.of(2013, 9, 17),
        "A well-known open world action game (dummy entry).",
        List.of(genres.get(0), genres.get(4)),
        List.of(new ParentPlatform(platforms.get(0)), new ParentPlatform(platforms.get(1)), new ParentPlatform(platforms.get(2))),
        List.of(publishers.get(7))
    ));

    out.add(new Game(
        4200, "Portal 2", "portal-2",
        "https://picsum.photos/seed/portal2/1200/800",
        4.62, 5, 5200, 95, 12,
        LocalDate.of(2011, 4, 19),
        "A classic puzzle-platform game (dummy entry).",
        List.of(genres.get(10-1), genres.get(5-1), genres.get(4-1)),
        List.of(new ParentPlatform(platforms.get(0))),
        List.of(publishers.get(0))
    ));

    // ensure stable ordering for deterministic pagination
    return out.stream()
        .sorted(Comparator.comparingLong(Game::id))
        .toList();
  }

  private String toSlug(String s) {
    return s.toLowerCase(Locale.ROOT)
        .replaceAll("[^a-z0-9\s-]", "")
        .trim()
        .replaceAll("\s+", "-");
  }

  private <T> List<T> pickDistinct(List<T> src, int n, Random r) {
    List<T> copy = new ArrayList<>(src);
    Collections.shuffle(copy, r);
    return copy.subList(0, Math.min(n, copy.size()));
  }

  public List<Game> games() { return games; }
  public List<Genre> genres() { return genres; }
  public List<Platform> platforms() { return platforms; }
  public List<Publisher> publishers() { return publishers; }
  public List<Store> stores() { return stores; }

  public List<Screenshot> screenshotsFor(long gameId) {
    return List.of(
        new Screenshot(1, "https://picsum.photos/seed/" + gameId + "-a/1280/720", "https://picsum.photos/seed/" + gameId + "-a/400/225"),
        new Screenshot(2, "https://picsum.photos/seed/" + gameId + "-b/1280/720", "https://picsum.photos/seed/" + gameId + "-b/400/225"),
        new Screenshot(3, "https://picsum.photos/seed/" + gameId + "-c/1280/720", "https://picsum.photos/seed/" + gameId + "-c/400/225"),
        new Screenshot(4, "https://picsum.photos/seed/" + gameId + "-d/1280/720", "https://picsum.photos/seed/" + gameId + "-d/400/225")
    );
  }

  public List<Movie> moviesFor(long gameId) {
    String preview = "https://picsum.photos/seed/movie-" + gameId + "/640/360";
    String urlMax = "https://example.com/videos/" + gameId + "/max.mp4";
    String url480 = "https://example.com/videos/" + gameId + "/480.mp4";
    return List.of(
        new Movie(
            10 + gameId,
            "Trailer",
            preview,
            new Movie.MovieData(
                new Movie.Video(urlMax),
                new Movie.Video(url480)
            )
        )
    );
  }
}
