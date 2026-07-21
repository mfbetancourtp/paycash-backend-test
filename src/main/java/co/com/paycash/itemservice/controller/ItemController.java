package co.com.paycash.itemservice.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.com.paycash.itemservice.dto.ItemSummary;
import co.com.paycash.itemservice.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8") // charset explícito: JSON UTF-8 por requerimiento de la prueba
@RequiredArgsConstructor
@Tag(name = "Items", description = "Operaciones sobre items")
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/titles")
    @Operation(summary = "Obtiene los títulos de items cuyo rating promedio es menor al indicado, paginados")
    public Page<String> getTitles(
            @Parameter(description = "Rating umbral", required = true) @RequestParam Double rating,
            @PageableDefault(size = 20) Pageable pageable) {
        return itemService.getTitles(rating, pageable);
    }

    @GetMapping("/items")
    @Operation(summary = "Lista los productos con su rating promedio, paginados")
    public Page<ItemSummary> getItems(@PageableDefault(size = 20) Pageable pageable) {
        return itemService.listItems(pageable);
    }

    @GetMapping("/items/top-rated")
    @Operation(summary = "Lista los productos mejor rankeados, filtrando por rating mínimo")
    public Page<ItemSummary> getTopRatedItems(
            @Parameter(description = "Rating mínimo") @RequestParam(defaultValue = "0") Double minRating,
            @PageableDefault(size = 20) Pageable pageable) {
        return itemService.listTopRated(minRating, pageable);
    }
}
