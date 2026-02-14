import java.util.Scanner;

public class Doctor {

    private String name;
    private int experience;

    public Doctor(String name, int experiance){
        this.name = name;
        this.experience = experiance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getExperiance(){
        return experience;
    }

    public void setExperiance(int experiance){
        this.experience = experience;
    }

    public void displayInfo(){
        System.out.println("Ismi: " + name + ", Tajribasi: " + experience + " yil");
    }

}
