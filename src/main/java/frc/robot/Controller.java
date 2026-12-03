package frc.robot;


public class Controller {

    private String name;

    public Controller(String param) {
        System.out.println("Hello World");
        name = param;
    }


    public void printer(String line) {
        System.out.println(line + "-" + name);
    }
}