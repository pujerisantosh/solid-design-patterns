package com.santosh.solid.openclosed;

public class DiscountService {

    private final DiscountStrategy discountStrategy;

    public DiscountService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateDiscount(double amount) {
        return discountStrategy.calculateDiscount(amount);
    }
    }

/*


Adding a new discount type requires modifying the existing
DiscountService, which increases the risk of regression and makes the class harder to maintain and test
 */
