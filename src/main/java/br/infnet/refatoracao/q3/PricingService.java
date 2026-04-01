package br.infnet.refatoracao.q3;

public class PricingService {

    public double calculatePrice(double basePrice, CustomerType customerType, boolean holiday) {
        double customerDiscount = customerDiscount(customerType);
        double holidayDiscount = holidayDiscount(holiday);
        double totalDiscount = customerDiscount + holidayDiscount;

        return applyDiscount(basePrice, totalDiscount);
    }

    private double customerDiscount(CustomerType customerType) {
        return switch (customerType) {
            case PREMIUM -> 0.10;
            case VIP -> 0.15;
            case REGULAR -> 0.0;
        };
    }

    private double holidayDiscount(boolean holiday) {
        return holiday ? 0.05 : 0.0;
    }

    private double applyDiscount(double basePrice, double discountRate) {
        return basePrice * (1 - discountRate);
    }
}
