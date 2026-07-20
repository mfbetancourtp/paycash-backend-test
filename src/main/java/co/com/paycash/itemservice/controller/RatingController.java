package co.com.paycash.itemservice.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.paycash.itemservice.dto.RatingRequest;
import co.com.paycash.itemservice.dto.RatingResponse;
import co.com.paycash.itemservice.service.RatingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/items/{id}/ratings", produces = MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8")
@RequiredArgsConstructor
@Tag(name = "Ratings", description = "Calificación de productos por usuarios anónimos identificados vía X-User-Id")
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    @Operation(summary = "Califica un producto; si el usuario ya lo había calificado, actualiza su calificación")
    public RatingResponse rateItem(
            @PathVariable Long id,
            @Parameter(description = "Identificador del usuario (UUID generado por el cliente)", required = true)
            @RequestHeader("X-User-Id") String userId,
            @Valid @RequestBody RatingRequest request) {
        Double averageRating = ratingService.rateItem(id, userId, request.rating());
        return new RatingResponse(id, averageRating);
    }
}
