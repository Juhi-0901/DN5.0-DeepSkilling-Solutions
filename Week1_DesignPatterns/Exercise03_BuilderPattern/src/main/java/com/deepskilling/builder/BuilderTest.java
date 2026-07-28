package com.deepskilling.builder;

public class BuilderTest {
    public static void main(String[] args) {
        Computer office = new Computer.Builder()
                .cpu("Intel i5-13400").ram("16GB DDR4").storage("512GB SSD").withWifi().build();

        Computer gaming = new Computer.Builder()
                .cpu("AMD Ryzen 9 7900X").ram("32GB DDR5").storage("2TB NVMe")
                .gpu("RTX 4080").motherboard("X670E").withBluetooth().withWifi().build();

        Computer server = new Computer.Builder()
                .cpu("Xeon Gold 6338").ram("256GB ECC").storage("8TB NVMe RAID").motherboard("Server Grade").build();

        System.out.println("Office : " + office);
        System.out.println("Gaming : " + gaming);
        System.out.println("Server : " + server);
    }
}
