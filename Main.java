import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Xirurg xirurg = new Xirurg("Ali Valiyev", 15, 500);

        Lor lor = new Lor("Olim Karimov", 8, true);

        System.out.println("-- Shifokor haqida ma'limot --");
        xirurg.displayInfo();;

        System.out.println("----------------------------");
        lor.displayInfo();
    }
}
