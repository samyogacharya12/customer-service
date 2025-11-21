package com.example.customer_service.dto;

import com.example.customer_service.enum_constant.Genre;

public record GenreUpdateRequest(Genre favoriteGenre) {
}
