package com.deepskilling.proxy;

public class ProxyTest {
    public static void main(String[] args) {
        Image img = new ProxyImage("https://cdn.example.com/photo.jpg");
        System.out.println("--- 1st display (loads) ---");
        img.display();
        System.out.println("--- 2nd display (cached) ---");
        img.display();
        System.out.println("--- 3rd display (cached) ---");
        img.display();
    }
}
