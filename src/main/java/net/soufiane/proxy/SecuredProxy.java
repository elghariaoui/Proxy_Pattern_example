package net.soufiane.proxy;

import net.soufiane.services.IService;

import java.util.Objects;

public class SecuredProxy implements IService {

    private IService target;
    private String password;
    @Override
    public double compute(int t) {
        if (Objects.equals(password, "1234")) {
            return target.compute(t);
        }else
        throw new RuntimeException("Not authorized");
    }

    public void setTarget(IService service) {
        this.target = service;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
