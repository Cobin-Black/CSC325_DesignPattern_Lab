package org.example;

public class Order
{
public void getOrder(String str){

     switch (str){
        case "Coffee":
        case "Latte":
        case "Cappuccino":
        case "Tea": return new LedTV();
        case "LCD": return new LCDTV();
        case "PLASMA": return new PlasmaTV();
        default: return new CRTTV();
    }
}}
