import java.util.List;

public class PancakeHouseMenuIterator implements Iterator{ //Concrete iterator
    List<MenuItem> items;
    int pos= 0;

    public PancakeHouseMenuIterator(List<MenuItem> items){
        this.items= items;
    }

    @Override
    public MenuItem next(){
        return items.get(pos++);
    }

    @Override
    public boolean hasNext(){
        return pos < items.size();
    }
}