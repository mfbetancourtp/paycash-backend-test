package co.com.paycash.itemservice.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import co.com.paycash.itemservice.exception.GlobalExceptionHandler;
import co.com.paycash.itemservice.service.ItemService;

@WebMvcTest(controllers = ItemController.class)
@org.springframework.context.annotation.Import(GlobalExceptionHandler.class)
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ItemService itemService;

    @Test
    void returnsTitlesAsUtf8Json() throws Exception {
        Page<String> page = new PageImpl<>(
                List.of("Auriculares Bluetooth", "Silla Ergonómica"),
                PageRequest.of(0, 20),
                2);
        when(itemService.getTitles(eq(3.5), any(Pageable.class))).thenReturn(page);

        mockMvc.perform(get("/titles").param("rating", "3.5"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.content[0]").value("Auriculares Bluetooth"))
                .andExpect(jsonPath("$.content[1]").value("Silla Ergonómica"));
    }

    @Test
    void returnsBadRequestWhenRatingIsMissing() throws Exception {
        mockMvc.perform(get("/titles"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
