package com.sagar.amazons.prac1;

enum SHIPPING {
    STANDARD_SHIPPING, EXPRESS_SHIPPING;
}

enum Members {
    PRIME_MEMBERS, NORMAL_MEMBERS;
}

class User {
    private final String name;
    private final Members memberType;

    User(String name, Members memberType) {
        this.name = name;
        this.memberType = memberType;
    }

    String getName() { return name; }
    Members getMemberType() { return memberType; }
}

class Order {
    private final int weight;          // in kg (assumed whole numbers)
    private final SHIPPING shipping;
    private final User user;

    Order(int weight, SHIPPING shipping, User user) {
        this.weight = weight;
        this.shipping = shipping;
        this.user = user;
    }

    int getWeight() { return weight; }
    SHIPPING getShipping() { return shipping; }
    User getUser() { return user; }
}

class ShippingCalculator {

    int shippingCost(Order order) {
        int weight = order.getWeight();
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }

        int basePrice = 5;
        int cost = basePrice + weight * 1;

        SHIPPING shipping = order.getShipping();               // shipping is on the order
        Members member = order.getUser().getMemberType();      // membership is on the user

        if (shipping == SHIPPING.STANDARD_SHIPPING && member == Members.PRIME_MEMBERS) {
            return 0;                                          // Prime: free standard
        }
        if (shipping == SHIPPING.EXPRESS_SHIPPING) {
            return 2 * cost;                                   // express: everyone pays double
        }
        return cost;                                           // normal member, standard
    }
}

public class Main {
    public static void main(String[] args) {
        ShippingCalculator calculator = new ShippingCalculator();

        User sagar = new User("Sagar", Members.PRIME_MEMBERS);
        User ravi  = new User("Ravi",  Members.NORMAL_MEMBERS);

        int weight = 5;   // 5 kg -> base cost = 5 + 5 = 10

        check(calculator, new Order(weight, SHIPPING.STANDARD_SHIPPING, sagar), 0);
        check(calculator, new Order(weight, SHIPPING.STANDARD_SHIPPING, ravi), 10);
        check(calculator, new Order(weight, SHIPPING.EXPRESS_SHIPPING,  sagar), 20);
        check(calculator, new Order(weight, SHIPPING.EXPRESS_SHIPPING,  ravi), 20);

        // Edge case: 0 kg -> only base price
        check(calculator, new Order(0, SHIPPING.STANDARD_SHIPPING, ravi), 5);

        // Edge case: negative weight -> must throw
        try {
            calculator.shippingCost(new Order(-10, SHIPPING.STANDARD_SHIPPING, ravi));
            System.out.println("FAIL  negative weight was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS  negative weight rejected: " + e.getMessage());
        }
    }

    private static void check(ShippingCalculator calc, Order order, int expected) {
        int actual = calc.shippingCost(order);
        String result = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s  %-6s %-15s %-17s %2d kg -> $%d (expected $%d)%n",
                result,
                order.getUser().getName(),
                order.getUser().getMemberType(),
                order.getShipping(),
                order.getWeight(),
                actual,
                expected);
    }
}