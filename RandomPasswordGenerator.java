package java_development.Level1;
import java.util.*;

public class RandomPasswordGenerator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random ran=new Random();
        String lower="abcdefghijklmnopqrstuvwxyz";
        String upper ="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String nums="0123456789";
        String special="!@#$%^&*()-_=+[{]}|;:',<.>/?";
        String combined="";
        System.out.print("Enter length of password: ");
        int len=sc.nextInt();
        sc.nextLine();
        System.out.print("Include lowercase letters? (y/n): ");
        if(sc.nextLine().equalsIgnoreCase("y")) combined +=lower;
        System.out.print("Include upperCase letters? (y/n): ");
        if(sc.nextLine().equalsIgnoreCase("y")) combined+=upper;
        System.out.print("Include numbers? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) combined+=nums;
        System.out.print("Include special characters? (y/n): ");
        if(sc.nextLine().equalsIgnoreCase("y")) combined+=special;
        if(combined.isEmpty()){
            System.out.println("Error: no character set selected");
        }
        StringBuilder password=new StringBuilder();
        for(int i=0;i<len;i++){
           int index=ran.nextInt(combined.length());
            password.append(combined.charAt(index));
        }System.out.println("Generated password: " + password);
    }
}

