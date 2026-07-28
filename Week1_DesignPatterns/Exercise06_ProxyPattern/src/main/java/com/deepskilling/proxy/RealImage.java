package com.deepskilling.proxy;

public class RealImage implements Image {
    private final String url;
    private byte[] data;

    public RealImage(String url) {
        this.url = url;
        loadFromRemote();
    }
    private void loadFromRemote() {
        System.out.println("[RealImage] Downloading " + url + " ...");
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        this.data = new byte[]{1,2,3,4};
        System.out.println("[RealImage] Done - " + data.length + " bytes.");
    }
    @Override public void display() {
        System.out.println("[RealImage] Displaying " + url);
    }
}
