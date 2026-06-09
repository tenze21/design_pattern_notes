import java.util.Iterator;

// The DinerMenu class uses an array to hold the menu items. 
public class DinerMenu implements Menu{ // Concrete aggregate
    static final int MAX_ITEMS= 6;
    int numberOfItems= 0;
    MenuItem[] menuItems;

    public DinerMenu(){
        menuItems= new MenuItem[MAX_ITEMS];
        addItem("Vegetarian BLT",
			"(Fakin') Bacon with lettuce & tomato on whole wheat", true, 2.99);
		addItem("BLT",
			"Bacon with lettuce & tomato on whole wheat", false, 2.99);
		addItem("Soup of the day",
			"Soup of the day, with a side of potato salad", false, 3.29);
		addItem("Hotdog",
			"A hot dog, with saurkraut, relish, onions, topped with cheese",
			false, 3.05);
		addItem("Steamed Veggies and Brown Rice",
			"Steamed vegetables over brown rice", true, 3.99);
		addItem("Pasta",
			"Spaghetti with Marinara Sauce, and a slice of sourdough bread",
			true, 3.89);
    } 

    public final void addItem(String name, String description, boolean vegetarian, double price){
        MenuItem item= new MenuItem(name, description, vegetarian, price);
        if(numberOfItems >= MAX_ITEMS){
            System.err.println("Sorry, menu is full!  Can't add item to menu");
        }else{
            menuItems[numberOfItems]= item;
            ++numberOfItems;
        }
    }

    /**
     * The getMenuItems method exposes the DineMenu class's inter implementation to the client.
     * The client need to handle the menu items depending on the data structure DinerMenu uses t maintain it internally. 
     */
    // public MenuItem[] getMenuItems(){
    //     return menuItems;
    // }

    /**
     * The createIterator method creates a DinerMenuIterator from the menuItems array and returns it to teh client.
     * 
     * The method returns the Iterator interface, which means the client doesn't need to know how the MenuItems are maintained in the 
     * DinerMenu nor does it need to know how the DinerMenuIterator is implemented.
     */
    @Override
    public Iterator<MenuItem> createIterator(){
        return new DinerMenuIterator(menuItems);
    }
}