package com.glop.users.exception.catalogue;

public class CatalogueNotFoundException extends CatalogueException{
    public CatalogueNotFoundException(String message) {
        super(message);
    }

    public CatalogueNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
