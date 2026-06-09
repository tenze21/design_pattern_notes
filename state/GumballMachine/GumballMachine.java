
public class GumballMachine {
    MachineState soldOuState;
    MachineState noQuarterState;
    MachineState hasQuarterState;
    MachineState soldState;
    MachineState winnerState;

    MachineState currentState;
    private int count;

    public GumballMachine(int count) {
        this.soldOuState = new SoldOutState(this);
        this.noQuarterState = new NoQuarterState(this);
        this.hasQuarterState = new HasQuarterState(this);
        this.soldState= new SoldState(this);
        this.winnerState= new WinnerState(this);

        this.count = count;

        if(count > 0) currentState= noQuarterState;
        else currentState= soldOuState;
    }

    public void refill(int nbr) {
        this.count += nbr;
        System.out.println("Machine refilled, new count is: " + this.count);
        currentState.refill();
    }

    public void releaseBall() {
        System.out.println("GUMBALL COMES OUT!");
        if(count > 0) this.count--;
    }

    public int getCount(){
        return this.count;
    }

    public void setState(MachineState state) {
        this.currentState = state;
    }

    public MachineState getState() {
        return this.currentState;
    }

    public void insertQuarter() {
        currentState.insertQuarter();
    }

    public void ejectQuarter() {
        currentState.ejectQuarter();
    }

    public void turnCrank() {
        if(currentState != hasQuarterState){
            System.err.println("need to pay first");
            return;
        }
        currentState.turnCrank();
        currentState.despense();
    }

    public MachineState getNoQuarterState(){
        return this.noQuarterState;
    }

    public MachineState getSoldOutState(){
        return this.soldOuState;
    }

    public MachineState getHasQuarterState(){
        return this.hasQuarterState;
    }

    public MachineState getSoldState(){
        return this.soldState;
    }

    public MachineState getWinnerState(){
        return this.winnerState;
    }

    @Override
    public String toString(){
        StringBuilder res= new StringBuilder();
        res.append("\nMighty Gumball, Inc.");
		res.append("\nJava-enabled Standing Gumball Model #2026");
		res.append("\nInventory: " + count + " gumball");
		if (count != 1) {
			res.append("s");
		}
		res.append("\n");
		res.append("Machine is " + currentState + "\n");
		return res.toString();
    }
}
