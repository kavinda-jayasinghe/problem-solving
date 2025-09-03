package org.example.factoryPattern;

public class Main {
    public static void main(String[] args) {
        Factory factory = new Factory();
        OS os=factory.getFactory("ios");
        os.getOS();

    }
}
