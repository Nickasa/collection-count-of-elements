package org.example;

public class Main {
    public static void main(String[] args) {
        Object[] list = new Object[]{true, "1", 1, "Java", 1.123, true, 1.123, false, "a" };

        System.out.println(ObjectUtils.countElements(list));
    }
}