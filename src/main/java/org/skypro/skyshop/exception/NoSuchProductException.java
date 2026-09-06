package org.skypro.skyshop.exception;

public class NoSuchProductException extends IllegalArgumentException {

    public NoSuchProductException(String message) {
        super(message);
    }

    public NoSuchProductException() {
        super("Product wasn't found");
    }
}