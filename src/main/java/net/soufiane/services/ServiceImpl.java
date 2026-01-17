package net.soufiane.services;

public class ServiceImpl implements IService {
    @Override
    public double compute(int t) {
        System.out.println("compute");
        return Math.cos(Math.PI * t / 100);
    }
}
