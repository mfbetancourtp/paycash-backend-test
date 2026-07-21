package co.com.paycash.itemservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.paycash.itemservice.dao.ItemRepository;
import co.com.paycash.itemservice.dto.ItemRequest;
import co.com.paycash.itemservice.dto.ItemSummary;
import co.com.paycash.itemservice.exception.ItemNotFoundException;
import co.com.paycash.itemservice.model.Item;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public Page<String> getTitles(Double rating, Pageable pageable) {
        // El cálculo del rating promedio (incluyendo el caso sin reviews = 0) ya
        // ocurre en la consulta del repositorio; aquí solo se proyectan los títulos.
        return itemRepository.findItemsWithAverageRatingLowerThan(rating, pageable)
                .map(Item::getTitle);
    }

    @Override
    public Page<ItemSummary> listItems(Pageable pageable) {
        return itemRepository.findAllItemSummaries(pageable);
    }

    @Override
    public Page<ItemSummary> listTopRated(Double minRating, Pageable pageable) {
        return itemRepository.findTopRatedItems(minRating, pageable);
    }

    @Override
    public Item createItem(ItemRequest request) {
        Item item = Item.builder()
                .title(request.title())
                .description(request.description())
                .build();
        return itemRepository.save(item);
    }

    @Override
    @Transactional
    public Item updateItem(Long id, ItemRequest request) {
        // No se llama a save(): la entidad queda administrada dentro de la transacción,
        // así que JPA persiste los cambios por dirty checking al hacer commit.
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
        item.setTitle(request.title());
        item.setDescription(request.description());
        return item;
    }

    @Override
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ItemNotFoundException(id);
        }
        itemRepository.deleteById(id);
    }
}
