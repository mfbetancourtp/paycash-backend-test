package co.com.paycash.itemservice.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import co.com.paycash.itemservice.dao.ItemRepository;
import co.com.paycash.itemservice.model.Item;

@ExtendWith(MockitoExtension.class)
class ItemServiceImplTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemServiceImpl itemService;

    @Test
    void returnsOnlyTitlesFromRepository() {
        Item item1 = Item.builder().title("Item A").build();
        Item item2 = Item.builder().title("Item B").build();
        PageRequest pageable = PageRequest.of(0, 10);
        Page<Item> itemsPage = new PageImpl<>(List.of(item1, item2), pageable, 2);
        when(itemRepository.findItemsWithAverageRatingLowerThan(3.0, pageable)).thenReturn(itemsPage);

        Page<String> titles = itemService.getTitles(3.0, pageable);

        assertThat(titles.getContent()).containsExactly("Item A", "Item B");
        assertThat(titles.getTotalElements()).isEqualTo(2);
    }
}
