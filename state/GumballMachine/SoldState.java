
public class SoldState implements MachineState {

    GumballMachine gumballMachine;

    public SoldState(GumballMachine machine) {
        this.gumballMachine = machine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("gumball on the way");
    }

    @Override
    public void ejectQuarter() {
        System.err.println("error: crank already turned");
    }

    @Override
    public void turnCrank() {
        System.err.println("error: gumball is already on the way");
    }

    @Override
    public void despense() {
        gumballMachine.releaseBall();
        if(gumballMachine.getCount() == 0){
            System.out.println("out of gumballs");
            gumballMachine.setState(gumballMachine.getSoldOutState());
        }else{
            gumballMachine.setState(gumballMachine.getNoQuarterState());
        }
    }

    @Override
    public void refill(){}

    @Override
    public String toString(){
        return "Sold state";
    }
}
