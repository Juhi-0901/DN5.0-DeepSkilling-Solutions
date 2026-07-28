package com.deepskilling.proxy;

public class ProxyImage implements Image {
    private final String url;
    private RealImage cached; // lazy + cached
    public ProxyImage(String url) { this.url = url; }
    @Override
    public void display() {
        if (cached == null) {
            cached = new RealImage(url);
        } else {
            System.out.println("[ProxyImage] Using cached copy of " + url);
        }
        cached.display();
    }
}
