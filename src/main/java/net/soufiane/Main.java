package net.soufiane;

import net.soufiane.controllers.Client;
import net.soufiane.proxy.ProxyCache;
import net.soufiane.services.IService;

public class Main {
    public static void main(String[] args) {
        IService proxy = new ProxyCache();
        Client client = new Client();
        client.setService(proxy);

        System.out.printf("Result: %.4f%n", client.perform(10));
        System.out.printf("Result: %.4f%n", client.perform(10));
        System.out.printf("Result: %.4f%n", client.perform(10));
    }
}