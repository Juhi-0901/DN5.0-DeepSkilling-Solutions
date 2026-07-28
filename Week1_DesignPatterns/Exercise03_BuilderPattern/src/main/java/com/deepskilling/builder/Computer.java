package com.deepskilling.builder;

public class Computer {
    private final String cpu;
    private final String ram;
    private final String storage;
    private final String gpu;
    private final String motherboard;
    private final boolean bluetooth;
    private final boolean wifi;

    private Computer(Builder b) {
        this.cpu = b.cpu;
        this.ram = b.ram;
        this.storage = b.storage;
        this.gpu = b.gpu;
        this.motherboard = b.motherboard;
        this.bluetooth = b.bluetooth;
        this.wifi = b.wifi;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", gpu='" + gpu + '\'' +
                ", motherboard='" + motherboard + '\'' +
                ", bluetooth=" + bluetooth +
                ", wifi=" + wifi +
                '}';
    }

    public static class Builder {
        private String cpu;
        private String ram;
        private String storage;
        private String gpu;
        private String motherboard;
        private boolean bluetooth;
        private boolean wifi;

        public Builder cpu(String cpu) { this.cpu = cpu; return this; }
        public Builder ram(String ram) { this.ram = ram; return this; }
        public Builder storage(String storage) { this.storage = storage; return this; }
        public Builder gpu(String gpu) { this.gpu = gpu; return this; }
        public Builder motherboard(String motherboard) { this.motherboard = motherboard; return this; }
        public Builder withBluetooth() { this.bluetooth = true; return this; }
        public Builder withWifi() { this.wifi = true; return this; }

        public Computer build() {
            if (cpu == null || ram == null) {
                throw new IllegalStateException("CPU and RAM are required.");
            }
            return new Computer(this);
        }
    }
}
