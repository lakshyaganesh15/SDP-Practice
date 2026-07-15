interface Discount {

    double calculateDiscount(double amount);

}
class RegularCustomer implements Discount {

    @Override
    public double calculateDiscount(double amount) {

        return amount * 0.05;

    }

}
class PremiumCustomer implements Discount {

    @Override
    public double calculateDiscount(double amount) {

        return amount * 0.10;

    }

}
class GoldCustomer implements Discount {

    @Override
    public double calculateDiscount(double amount) {

        return amount * 0.20;

    }

}
class DiscountCalculator {

    public double calculate(Discount discount, double amount) {

        return discount.calculateDiscount(amount);

    }

}
public class Main {

    public static void main(String[] args) {

        Discount discount = new PremiumCustomer();

        DiscountCalculator calculator = new DiscountCalculator();

        double amount = 5000;

        double discountAmount = calculator.calculate(discount, amount);

        System.out.println("Discount = " + discountAmount);

        System.out.println("Final Amount = " + (amount - discountAmount));

    }

}
