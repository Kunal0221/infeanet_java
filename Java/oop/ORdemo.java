package oop;

public class ORdemo extends sub {
    int age = 24;

    public void display(){
        System.out.println("parent class variable value: "+ super.age);
        System.out.println("child class variable value: "+ age);


    }
    public static void main(String[] args) {
        ORdemo o = new ORdemo();
        o.display();


    }
}


class sub {
    int age = 18;
}