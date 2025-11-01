package com.example.demo.book;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record BookRequest(
        @NotBlank String title,
        @NotBlank String author,
        @PositiveOrZero BigDecimal price
) {}
