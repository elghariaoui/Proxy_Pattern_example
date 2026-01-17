package net.soufiane;

import net.soufiane.controllers.Client;
import net.soufiane.proxy.ProxyCache;
import net.soufiane.proxy.SecuredProxy;
import net.soufiane.services.IService;
import net.soufiane.services.ServiceImpl;

public class Main2 {
    public static void main(String[] args) {
        IService service = new ProxyCache();
        SecuredProxy securedProxy = new SecuredProxy();
        securedProxy.setTarget(service);
        securedProxy.setPassword("1234");
        Client client = new Client();
        client.setService(securedProxy);

        System.out.printf("Result: %.4f%n", client.perform(10));
        System.out.printf("Result: %.4f%n", client.perform(10));
        System.out.printf("Result: %.4f%n", client.perform(10));
    }
}

