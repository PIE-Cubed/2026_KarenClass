package frc.robot;
import java.lang.Math;
import edu.wpi.first.wpilibj.XboxController;

public class Controller {
    //These are class variables
    private ZorroController zorro;
    private XboxController  xbox;

    //This is a constructor
    public Controller() {
        zorro = new ZorroController(0);
        xbox  = new XboxController(1);
    }


    // These are the functions
    public double getForwardPowerFwdPositive() {
        double fwdPower;

        fwdPower = zorro.getLeftY();
        fwdPower = Math.pow(fwdPower, 3);
        
        return fwdPower;
    }

    public double getStrafePowerLeftPositive() {
        double strafePower;

        strafePower = zorro.getLeftX();
        strafePower = Math.pow(strafePower, 3);

        return strafePower * -1;
    }
    
    public double getRotatePowerCcwPositive() {
        double rotatePower;

        rotatePower = zorro.getRightX();
        rotatePower = Math.pow(rotatePower, 3);

        return rotatePower * -1;
    }
}