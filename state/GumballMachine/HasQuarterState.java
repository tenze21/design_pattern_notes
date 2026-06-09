
import java.util.Random;

public class HasQuarterState implements MachineState{
    Random randomWinner= new Random(System.currentTimeMillis());
    GumballMachine gumballMachine;
    public HasQuarterState(GumballMachine machine){
        this.gumballMachine= machine;
    }

    @Override
    public void insertQuarter(){
        System.err.println("error: quarter already inserted");
    }

    @Override
    public void ejectQuarter(){
        System.out.println("quarter returned");
        gumballMachine.setState(gumballMachine.getNoQuarterState());
    }

    @Override
    public void turnCrank(){
        System.out.println("crank turned...");
        int winner= randomWinner.nextInt(10);
        if(winner == 0 && gumballMachine.getCount() > 1){
            gumballMachine.setState(gumballMachine.getWinnerState());
        }else{
            gumballMachine.setState(gumballMachine.getSoldState());
        }
    }

    @Override
    public void despense(){
        System.err.println("error: no gum ball despensed");
    }

    @Override
    public void refill(){}


    @Override
    public String toString(){
        return "Has quarter";
    }
}