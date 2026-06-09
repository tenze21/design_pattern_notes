public class MenuItem extends MenuComponent{
    String name;
    String description;
    boolean vegeterian;
    double price;
    
    public MenuItem(String name, String description, boolean vegeterian, double price){
        this.name= name;
        this.description= description;
        this.vegeterian= vegeterian;
        this.price= price;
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
    public boolean  isVegetarian(){
        return this.vegeterian;
    }

    @Override
    public double getPrice(){
        return this.price;
    }

    @Override
    public void print(){
        System.out.print(" " + getName());
        if(isVegetarian()){
            System.out.print("(v)");
        }
        System.out.println(", " + getPrice());
        System.out.println("   -- " + getDescription());
    }
}