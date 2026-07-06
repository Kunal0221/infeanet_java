package oop;

import javax.management.MBeanAttributeInfo;

interface Greeting{
    void sayHello(String name);
}

public class lamda {
    static void main(String[] args) {
        Greeting oldway = new Greeting() {
            @Override
            public void sayHello(String name) {
                System.out.println("Hello, "+name);
            }
        };

        Greeting newway = name -> System.out.println("Hello, "+name);

        oldway.sayHello("Draupadi");
        newway.sayHello("Takshashila");
    }
}
