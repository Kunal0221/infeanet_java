package oop;

public class Demo {
    int i;
    String d;
    String n;
    int s;


    public void getData(int i , String d, String n, int s){
        this.i = i;
        this.d = d;
        this.n = n;
        this.s = s;

    }
    public void showData(){
        System.out.println(n+" || "+i+" || "+d+" || "+s);

    }

    static void main(String[] args) {
        System.out.println("The Employees Data: ");
        Demo d1 = new Demo();
        d1.getData(1002, "Finance", "Kunal", 110000);
        d1.showData();

        Demo d2 = new Demo();
        d2.getData(1004, "Management", "Tanish", 35000);
        d2.showData();

        Demo d3 = new Demo();
        d3.getData(1008, "Design", "Omkar", 30000);
        d3.showData();

        Demo d4 = new Demo();
        d4.getData(1012, "DataBase", "Atharva", 100000);
        d4.showData();
    }
}

