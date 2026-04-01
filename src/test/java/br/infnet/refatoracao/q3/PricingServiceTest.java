package br.infnet.refatoracao.q3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PricingServiceTest {

    private final PricingService pricingService = new PricingService();

    @Test
    void shouldApplyPremiumAndHolidayDiscounts() {
        double finalPrice = pricingService.calculatePrice(100.0, CustomerType.PREMIUM, true);

        assertEquals(85.0, finalPrice);
    }
}
