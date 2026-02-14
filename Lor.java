import java.util.Scanner;

public class Lor extends Doctor{
    private boolean performSurgey;

    public Lor(String name, int experiance, boolean performSurgey){
        super(name, experiance);
        this.performSurgey = performSurgey;
    }

    public void displayInfo(){
        System.out.print("Lor ->");
        super.displayInfo();
        System.out.println("Xirurgik amaliyot o'taydimi: " + (performSurgey ? "Ha" : "Yo'q"));
    }
}
