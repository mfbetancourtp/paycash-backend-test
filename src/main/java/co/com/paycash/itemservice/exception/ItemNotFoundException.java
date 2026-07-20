package co.com.paycash.itemservice.exception;

public class ItemNotFoundException extends RuntimeException {

    public ItemNotFoundException(Long itemId) {
        super("Item no encontrado con id " + itemId);
    }
}
