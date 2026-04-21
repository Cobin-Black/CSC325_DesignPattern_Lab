package org.example;

public abstract class Beverage implements Drink {
    protected String size;
    protected String milk;
    protected String sweetener;

    public void setSize(String size) { this.size = size; }
    public void setMilk(String milk) { this.milk = milk; }
    public void setSweetener(String sweetener) { this.sweetener = sweetener; }

    public String getSize() { return size; }
    public String getMilk() { return milk; }
    public String getSweetener() { return sweetener; }
}