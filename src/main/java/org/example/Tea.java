package org.example;

public class Tea extends Beverage
{
    private final boolean iced;

    public Tea(Tea.Builder builder) {
        super("Tea", builder.size, builder.milk, builder.sweetener);

        this.iced = builder.iced;
    }

    @Override
    public void specifics() {
        System.out.println((iced ? "Iced" : "Hot") + " " + name);
        System.out.println("  Size: " + size);
        System.out.println("  Milk: " + milk);
        System.out.println("  Sweetener: " + sweetener);
    }

    public static class Builder {
        // Required fields
        private final String size;
        private final String milk;
        private final String sweetener;
        private final boolean iced;

        public Builder(String size, String milk, String sweetener, boolean iced) {
            this.size = size;
            this.milk = milk;
            this.sweetener = sweetener;
            this.iced = iced;
        }

        public Tea.Builder shots(int shots) {
            return this;
        }

        public Tea build() {
            return new Tea(this);
        }
    }
}
