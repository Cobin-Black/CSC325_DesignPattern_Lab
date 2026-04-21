package org.example;

public class Latte extends Beverage
{
    private final int shots;
    private final boolean iced;

    public Latte(Latte.Builder builder) {
        super("Latte", builder.size, builder.milk, builder.sweetener);

        this.shots = builder.shots;
        this.iced = builder.iced;
    }

    @Override
    public void specifics() {
        System.out.println((iced ? "Iced" : "Hot") + " " + name);
        System.out.println("  Size: " + size);
        System.out.println("  Shots: " + shots);
        System.out.println("  Milk: " + milk);
        System.out.println("  Sweetener: " + sweetener);
    }

    public static class Builder {
        // Required fields
        private final String size;
        private final String milk;
        private final String sweetener;
        private final boolean iced;

        // Optional field
        private int shots = 0;

        public Builder(String size, String milk, String sweetener, boolean iced) {
            this.size = size;
            this.milk = milk;
            this.sweetener = sweetener;
            this.iced = iced;
        }

        public Latte.Builder shots(int shots) {
            this.shots = shots;
            return this;
        }

        public Latte build() {
            return new Latte(this);
        }
    }
}
