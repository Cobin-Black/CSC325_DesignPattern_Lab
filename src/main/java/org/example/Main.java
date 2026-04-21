package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        Order shop = new Order();

        // Creating a customized Coffee using the Factory and Builder
        Drink myCoffee = shop.getOrder("Coffee", "Large", "Oat", "Honey", true, 3);
        Drink myLatte = shop.getOrder("Latte", "Small", "Almond", "Sugar", false, 0);
        Drink myCappuccino = shop.getOrder("Cappuccino", "Medium", "Soy", "None", false, 1);
        Drink myTea = shop.getOrder("Tea", "Large", "Skim", "Stevia", true, 0);

        System.out.println("Coffee Order:");
        myCoffee.specifics();

        System.out.println("\nLatte Order:");
        myLatte.specifics();

        System.out.println("\nCappuccino Order:");
        myCappuccino.specifics();

        System.out.println("\nTea Order");
        myTea.specifics();
    }
}