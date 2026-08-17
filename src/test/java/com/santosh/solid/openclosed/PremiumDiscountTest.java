package com.santosh.solid.openclosed;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PremiumDiscountTest {


    @Test
    void shouldCalculatePremiumDiscount() {

        // Arrange
        DiscountStrategy strategy = new PremiumDiscount();
        DiscountService service = new DiscountService(strategy);

        // Act
        double discount = service.calculateDiscount(1000);

        // Assert
        assertEquals(100.0, discount);
    }

}


/*


OCP = Add new behavior by extending the system, rather than modifying stable existing code.
 */