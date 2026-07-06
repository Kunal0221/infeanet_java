package project;

import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;


public class Bank {

    public void takeInfo(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Name: ");
        String name = sc.nextLine();

        System.out.println("Enter your Account Number: ");
        int Acc_no = sc.nextInt();
        System.out.println("------|| Account is Created ||-------");

        System.out.println("Enter Ammount to add: ");
        int ammount = sc.nextInt();
        System.out.println("--------------------------------");

        if(ammount>0){
            addBalance(ammount);
        }

        System.out.println("Enter Ammount to Withdraw: ");
        int amm = sc.nextInt();

        if(amm>0){
            withBalance(amm);
        }
    }

    int Balance;

    public void addBalance(int Balance){
        this.Balance = Balance;
        System.out.println("Name: Kunal Mahamuni");
        System.out.println(Balance+" Ammount Added to your Account");

    }
    public void withBalance(int bal){
        int tot = Balance-bal;
        System.out.println("Ammount Withdrawn from your Account is:"+ bal);
        System.out.println("Available balance: "+tot);

    }
    public static void main(String[] args) {
        Bank kunal = new Bank();
        kunal.takeInfo();
    }

}
