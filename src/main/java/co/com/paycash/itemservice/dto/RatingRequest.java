package co.com.paycash.itemservice.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record RatingRequest(
        @NotNull @DecimalMin("0") @DecimalMax("5") Double rating) {
}
