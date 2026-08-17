package com.santosh.solid.openclosed;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountServiceTest {


    @Test
    void shouldCalculateRegularDiscount() {

        // Arrange
        DiscountStrategy strategy = new RegularDiscount();
        DiscountService service = new DiscountService(strategy);

        // Act
        double discount = service.calculateDiscount(1000);

        // Assert
        assertEquals(50.0, discount);
    }

}