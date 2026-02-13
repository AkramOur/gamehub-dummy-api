package com.gamehub.api.dto;

import java.util.List;

public record PageResponse<T>(
    int count,
    String next,
    String previous,
    List<T> results
) {}
