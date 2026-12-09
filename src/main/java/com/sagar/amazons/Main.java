package com.sagar.amazons;

import java.util.Map;
import java.util.Objects;

enum SHIPPING {
    STANDARD_SHIPPING,
    EXPRESS_SHIPPING,
    OVERNIGHT_SHIPPING
}

enum Members {
    PRIME_MEMBERS,
    NORMAL_MEMBERS
}

final class Order {
    private final int weight;
    private final SHIPPING shipping;
    private final Members members;

    Order(int weight, SHIPPING shipping, Members members) {
        if (weight < 0) {
            throw new IllegalArgumentException("Weight must be non-negative");
        }
        this.weight = weight;
        this.shipping = Objects.requireNonNull(shipping, "shipping");
        this.members = Objects.requireNonNull(members, "members");
    }

    int getWeight() {
        return weight;
    }

    SHIPPING getShipping() {
        return shipping;
    }

    Members getMembers() {
        return members;
    }
}

interface ShippingPricingStrategy {
    long calculate(long baseCost);
}

interface MembershipPolicy {
    long apply(SHIPPING shipping, long shippingPrice);
}

final class ShippingCostCalculator {
    private final Map<SHIPPING, ShippingPricingStrategy> shippingStrategies =
            Map.of(
                    SHIPPING.STANDARD_SHIPPING, baseCost -> baseCost,
                    SHIPPING.EXPRESS_SHIPPING, baseCost -> 2 * baseCost,
                    SHIPPING.OVERNIGHT_SHIPPING, baseCost -> 3 * baseCost
            );

    private final Map<Members, MembershipPolicy> membershipPolicies =
            Map.of(
                    Members.NORMAL_MEMBERS, (shipping, price) -> price,
                    Members.PRIME_MEMBERS, (shipping, price) -> {
                        if (shipping == SHIPPING.STANDARD_SHIPPING) {
                            return 0;
                        }
                        return price;
                    }
            );

    public long shippingCost(Order order) {
        // $5 base + $1 per whole kilogram.
        long baseCost = 5L + order.getWeight();

        ShippingPricingStrategy strategy = shippingStrategies.get(order.getShipping());
        if (strategy == null) {
            throw new IllegalStateException("Missing pricing rule for " + order.getShipping());
        }
        long shippingPrice = strategy.calculate(baseCost);

        MembershipPolicy policy = membershipPolicies.get(order.getMembers());
        if (policy == null) {
            throw new IllegalStateException("Missing membership policy for " + order.getMembers());
        }
        return policy.apply(order.getShipping(), shippingPrice);
    }
}

public class Main {
    public static void main(String[] args) {
        ShippingCostCalculator calculator = new ShippingCostCalculator();

        System.out.println(calculator.shippingCost(
                new Order(5, SHIPPING.STANDARD_SHIPPING, Members.NORMAL_MEMBERS))); // 10

        System.out.println(calculator.shippingCost(
                new Order(5, SHIPPING.STANDARD_SHIPPING, Members.PRIME_MEMBERS))); // 0

        System.out.println(calculator.shippingCost(
                new Order(5, SHIPPING.EXPRESS_SHIPPING, Members.NORMAL_MEMBERS))); // 20

        System.out.println(calculator.shippingCost(
                new Order(5, SHIPPING.EXPRESS_SHIPPING, Members.PRIME_MEMBERS))); // 20

        System.out.println(calculator.shippingCost(
                new Order(5, SHIPPING.OVERNIGHT_SHIPPING, Members.PRIME_MEMBERS))); // 30
    }
}