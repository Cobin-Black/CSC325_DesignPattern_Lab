package org.example;

public class Order {
    public Drink getOrder(String type, boolean iced) {
        //iced only gets used as an input for drinks that can be iced
        switch (type) {
            case "Coffee":     return new Coffee(iced);
            case "Latte":      return new Latte(iced);
            case "Cappuccino": return new Cappuccino();
            case "Tea":        return new Tea(iced);
            default:           return null;
        }
    }
}
