package co.com.paycash.itemservice.dto;

import jakarta.validation.constraints.NotBlank;

public record ItemRequest(@NotBlank String title, String description) {
}
