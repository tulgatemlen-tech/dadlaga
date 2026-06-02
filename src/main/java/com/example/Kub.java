package com.example;

public class Kub {
    private double side;

    public Kub(double s){
        this.side = s;
    }
    public double getSide(){
        return side;
    } 

    public double getVolume(){
        return Math.pow(this.side, 3);
    }
    
    public double getField(){
        return 4*Math.pow(this.side, 2);
    } 
}
