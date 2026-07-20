package co.com.paycash.itemservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.paycash.itemservice.dto.ItemRequest;
import co.com.paycash.itemservice.dto.ItemSummary;
import co.com.paycash.itemservice.model.Item;

public interface ItemService {

    Page<String> getTitles(Double rating, Pageable pageable);

    Page<ItemSummary> listItems(Pageable pageable);

    Page<ItemSummary> listTopRated(Double minRating, Pageable pageable);

    Item createItem(ItemRequest request);

    Item updateItem(Long id, ItemRequest request);

    void deleteItem(Long id);
}
