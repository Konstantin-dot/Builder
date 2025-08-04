package org.example;

public class Main {
    public static void main(String[] args) {
        org.example.GamingPC budgetPC = new org.example.GamingPC.Builder("Intel Core i5", "NVIDIA RTX 4060")
                .ram(16)
                .build();

        org.example.GamingPC topPC = new org.example.GamingPC.Builder("Intel Core i9", "NVIDIA RTX 5090")
                .ram(64)
                .ssd(2048)
                .waterCooling(true)
                .rgb(true)
                .build();

        System.out.println("Бюджетный ПК: " + budgetPC);
        System.out.println("Топовый ПК: " + topPC);
    }
}
