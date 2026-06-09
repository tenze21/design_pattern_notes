import java.util.ArrayList;
import java.util.List;


/**
 * All concrete Menu classes need to implement the Menu interface, which means each concrete Menu is responsible for creating
 * the appropriate concrete Iterator class.
 */
public class Menu extends MenuComponent{ // Aggregate interface
    List<MenuComponent> menuComponents = new ArrayList<>();
    String name;
    String description;

    public Menu(String name, String description){
        this.name= name;
        this.description= description;
    }

    @Override
    public void add(MenuComponent menuComponent){
        menuComponents.add(menuComponent);
    }

    @Override
    public void remove(MenuComponent menuComponent){
        menuComponents.remove(menuComponent);
    }

    @Override
    public MenuComponent getChild(int i){
        return menuComponents.get(i);
    }

    @Override
    public String getName(){
        return this.name;
    }

    @Override
    public String getDescription(){
        return this.description;
    }

    @Override
    public void print(){
        System.out.print("\n" + getName());
        System.out.println(", " + getDescription());
        System.out.println("--------------------");
        for(MenuComponent menuComponent: menuComponents){
            menuComponent.print();
        }
    }
}
