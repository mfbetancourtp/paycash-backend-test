package co.com.paycash.itemservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ItemService {

    Page<String> getTitles(Double rating, Pageable pageable);
}
