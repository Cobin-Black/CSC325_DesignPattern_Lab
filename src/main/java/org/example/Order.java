package org.example;

public class Order {
    public Drink getOrder(String type, String size, String milk, String sweetener, boolean iced, int shots) {
        //iced only gets used as an input for drinks that can be iced
        switch (type) {
            case "Coffee":     return new Coffee.Builder(size, milk, sweetener, iced).shots(shots).build();
            case "Latte":      return new Latte.Builder(size, milk, sweetener, iced).shots(shots).build();
            case "Cappuccino": return new Cappuccino.Builder(size, milk, sweetener).shots(shots).build();
            case "Tea":        return new Tea.Builder(size, milk, sweetener, iced).shots(shots).build();
            default:           return null;
        }
    }
}
