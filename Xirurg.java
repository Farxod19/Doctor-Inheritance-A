import java.util.Scanner;

public class Xirurg extends Doctor{
    private int operationCount;
    
    public Xirurg(String name, int experiance, int operationCount){
        super(name, experiance);
        this.operationCount = operationCount;
    }

    public void displayInfo(){
        System.out.print("Xiturg ->");
        super.displayInfo();
        System.out.println("O'tkazilgan operatsiyalar soni: " + operationCount);
    }
}
