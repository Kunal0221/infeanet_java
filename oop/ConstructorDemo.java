package oop;

import Basic.noob;

public class ConstructorDemo {
    ConstructorDemo(){
        System.out.println("the world is my territory");
        System.out.println("it is from constructor ");


    }
    ConstructorDemo(String name){
        System.out.println("The Students Name Is: "+ name);
    }
    public static void test(){
        System.out.println("Don ko pakadna mushkil hi nahi na mumkin hain");
    }

    public static void main(String[] args) {
        new ConstructorDemo();
        new ConstructorDemo("Kunal");
        new ConstructorDemo("John");
        new ConstructorDemo("Tanish");
        test();
        noob.temp();
    }

}
