// The state interface, defines all the methods the states need to implement 
public interface MachineState{
    public void insertQuarter();
    public void ejectQuarter();
    public void turnCrank();
    public void despense();
    public void refill();
}