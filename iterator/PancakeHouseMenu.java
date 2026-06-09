import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


/**
 * The PancakeHouseMenu class uses an ArrayList to hold the menu items.
 */
public class PancakeHouseMenu implements Menu{//Concrete aggregate
    List<MenuItem> menuItems;
    public PancakeHouseMenu(){
        menuItems= new ArrayList<>();

        addItem("K&B's pancake breakfast", "Pancakes with scrambled eggs and toast", true, 2.99);

        addItem("Regular pancake breakfast", "Pancakes with fired eggs and sausage", true, 2.99);

        addItem("Blueberry pancakes", "Pancakes made with fresh blue berries", true, 3.49);

        addItem("Waffles", "Waffles with your choice of blue berries or straw berries", true, 3.59);
    }

    public final void addItem(String name, String description, boolean vegetarian, double price){
        menuItems.add(new MenuItem(name, description, vegetarian, price));
    }

    public List<MenuItem> getMenuItems(){
        return menuItems;
    }

    @Override
    public Iterator<MenuItem> createIterator(){
        return menuItems.iterator();
    }
}