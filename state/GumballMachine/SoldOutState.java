
public class SoldOutState implements MachineState {

    GumballMachine gumballMachine;

    public SoldOutState(GumballMachine machine) {
        this.gumballMachine = machine;
    }

    @Override
    public void insertQuarter() {
        System.err.println("error: cannot insert quarter, machine is already sold out");
    }

    @Override
    public void ejectQuarter() {
        System.err.println("error: cannot eject, no quarter inserted");
    }

    @Override
    public void turnCrank() {
        System.err.println("error: no gumballs");
    }

    @Override
    public void despense() {
        System.err.println("error: machine sold out");
    }

    @Override
    public void refill(){
        gumballMachine.setState(gumballMachine.getNoQuarterState());
    }

    @Override
    public String toString(){
        return "Sold out state";
    }
}
