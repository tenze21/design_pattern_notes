public class WinnerState implements MachineState{
    GumballMachine gumballMachine;

    public WinnerState(GumballMachine machine) {
        this.gumballMachine = machine;
    }

    @Override
    public void insertQuarter() {
		System.out.println("Please wait, we're already giving you a Gumball");
	}
    
    @Override
	public void ejectQuarter() {
		System.out.println("Please wait, we're already giving you a Gumball");
	}
    
    @Override
	public void turnCrank() {
		System.out.println("Turning again doesn't get you another gumball!");
	}

    @Override
    public void refill(){}

    @Override
    public void despense() {
		gumballMachine.releaseBall();
		if (gumballMachine.getCount() == 0) {
			gumballMachine.setState(gumballMachine.getSoldOutState());
		} else {
			gumballMachine.releaseBall();
			System.out.println("YOU'RE A WINNER! You got two gumballs for your quarter");
			if (gumballMachine.getCount() > 0) {
				gumballMachine.setState(gumballMachine.getNoQuarterState());
			} else {
            	System.out.println("Oops, out of gumballs!");
				gumballMachine.setState(gumballMachine.getSoldOutState());
			}
		}
	}
}