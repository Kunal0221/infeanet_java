package oop;

class Jhad{
    void avaj(){
        System.out.println("zhulzhul-salsal");
    }
}

public class AnoDemo {
    public static void main(String[] args) {
        Jhad vakya = new Jhad() {
            @Override
            void avaj() {
                super.avaj();
                System.out.println("vushhhh-sulsulsul");
            }
        };

        vakya.avaj();

    }

}

