import java.util.Iterator;

public class DinerMenuIterator implements Iterator<MenuItem>{ //Concrete iterator
    MenuItem[] menuItems;
    int pos= 0; // maintains the current position of the iteration over the array.
    public DinerMenuIterator(MenuItem[] menuItems){
        this.menuItems= menuItems;
    }

    @Override
    public MenuItem next(){
        return menuItems[pos++];
    }

    @Override
    public boolean hasNext(){
        // The second check is required because the menuItems array is already defined to the MAX size, which means just checking if we are at the end of teh array would be wrong. 
        return (pos < menuItems.length && menuItems[pos] != null);
    }

    @Override
    public void remove(){
        throw new UnsupportedOperationException("Menu items cannot be removed.");
    }
}