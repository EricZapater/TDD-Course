package org.example;

import static org.junit.jupiter.api.Assertions.*;

class ProductInventoryTest {

    @org.junit.jupiter.api.Test
    void addStock() {
        ProductInventory productinventory =  new ProductInventory();
        productinventory.addStock("test1", 2);

        assertEquals(2, productinventory.checkStock("test1"));
    }

    @org.junit.jupiter.api.Test
    void removeStock() {
        ProductInventory productInventory = new ProductInventory();


        productInventory.addStock("test1", 5);
        productInventory.removeStock("test1", 2);

        assertEquals(3, productInventory.checkStock("test1"));
    }

    @org.junit.jupiter.api.Test
    void removeStockWhenEmpty(){
        var productId = "test1";
        var initialStock = 1000;
        var quantityToRemove = 1500;

        ProductInventory productInventory = new ProductInventory();

        var expectedErrorMessage = "Not enough stock available for " + productId;

        var thrownMessage = assertThrows(IllegalArgumentException.class, () -> productInventory.removeStock(productId, quantityToRemove));

        assertEquals(expectedErrorMessage, thrownMessage.getMessage());
    }

    @org.junit.jupiter.api.Test
    void checkQuantity(){
        var productId = "test1";
        var initialStock = 1000;
        var addedStock = 500;
        var expectedStock = 1500;
        ProductInventory productInventory = new ProductInventory();

        productInventory.addStock(productId, initialStock);
        productInventory.addStock(productId, addedStock);

        int stock = productInventory.checkStock(productId);

        assertEquals(expectedStock, stock);
    }



}