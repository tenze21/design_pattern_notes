
/**
 * The Iterator allows the waitress to be decoupled from the actual implementation of the concrete classes,
 * she doesn't need to know if a menu is implemented with an array or an ArrayList. 
 * 
 * By writing an interface for the Menu we reduce the dependency between the Waitress and the concrete classes.
 */
public class Waitress{// Client
    MenuComponent allMenus;

    public Waitress(MenuComponent allMenus){
        this.allMenus= allMenus;
    }

    public void printMenu(){
        allMenus.print();
    }
}