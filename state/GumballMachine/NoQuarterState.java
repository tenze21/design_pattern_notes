public class NoQuarterState implements MachineState{
    GumballMachine gumballMachine;
    public NoQuarterState(GumballMachine machine){
        this.gumballMachine= machine;
    }

    @Override
    public void insertQuarter(){
        gumballMachine.setState(gumballMachine.getHasQuarterState());
        System.out.println("inserted a quarter");
    }

    @Override
    public void ejectQuarter(){
        System.err.println("error: no quarter inserted");
    }

    @Override
    public void turnCrank(){
        System.err.println("error: no quarter");
    }

    @Override
    public void despense(){
        System.err.println("error: need to pay first");
    }

    @Override
    public void refill(){}

    @Override
    public String toString(){
        return "No quarter";
    }
}