package org.example;

public class Coffee extends Beverage {
    private int shots;
    private boolean iced;

    public Coffee(boolean iced) {
        this.iced = iced;
    }

    public void setShots(int shots) { this.shots = shots; }
    public int getShots() { return shots; }
    public boolean isIced() { return iced; }

    @Override
    public void specifics() {
        System.out.println((iced ? "Iced" : "Hot") + " Coffee");
        System.out.println("  Size: " + size);
        System.out.println("  Shots: " + shots);
        System.out.println("  Milk: " + milk);
        System.out.println("  Sweetener: " + sweetener);
    }
}
