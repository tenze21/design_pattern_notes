import java.util.Iterator;
import java.util.List;

/**
 * The Iterator allows the waitress to be decoupled from the actual implementation of the concrete classes,
 * she doesn't need to know if a menu is implemented with an array or an ArrayList. 
 * 
 * By writing an interface for the Menu we reduce the dependency between the Waitress and the concrete classes.
 */
public class Waitress{// Client
    List<Menu> menus;

    public Waitress(List<Menu> menus){
        this.menus= menus;
    }

    public void printMenu(){
        Iterator<Menu> itr= menus.iterator();
        System.out.println("MENU\n----");
        while(itr.hasNext()){
            Menu menu= itr.next();
            System.out.println("----------------------");
            printMenu(menu.createIterator());
        }
    }

    private void printMenu(Iterator<MenuItem> itr){
        while(itr.hasNext()){
            MenuItem item= itr.next();
            System.out.print(item.getName() + ", ");
            System.out.print(item.getPrice() + " -- ");
            System.out.println(item.getDescription());
        }
    }
}