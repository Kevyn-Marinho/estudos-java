package com.kms.primeira_api.dto;

import java.util.List;

public record PagedData<T> (
    int page,
    int pageSize,
    long total,
    List<T> list){ }
