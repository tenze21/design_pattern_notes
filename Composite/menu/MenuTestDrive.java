

public class MenuTestDrive{
    public static void main(String[] args) {
        MenuComponent pancakeHouseMenu= new Menu("PANCAKE HOUSE MENU", "Breakfast");
        MenuComponent dinerMenu= new Menu("DINER MENU", "Lunch");
        MenuComponent cafeMenu= new Menu("CAFE MENU", "Dinner");
        MenuComponent desertMenu= new Menu("DESERT MENU", "Desert");

        MenuComponent allMenus= new Menu("ALL MENUS", "All menus combined");

        allMenus.add(pancakeHouseMenu);
        allMenus.add(dinerMenu);
        allMenus.add(cafeMenu);

        dinerMenu.add(new MenuItem("Vegetarian BLT",
			"(Fakin') Bacon with lettuce & tomato on whole wheat", true, 2.99));
        dinerMenu.add(new MenuItem("BLT",
			"Bacon with lettuce & tomato on whole wheat", false, 2.99));
        dinerMenu.add(new MenuItem("Soup of the day",
			"Soup of the day, with a side of potato salad", false, 3.29));
        dinerMenu.add(new MenuItem("Hotdog",
			"A hot dog, with saurkraut, relish, onions, topped with cheese",
			false, 3.05));
        dinerMenu.add(new MenuItem("Steamed Veggies and Brown Rice",
			"Steamed vegetables over brown rice", true, 3.99));
        dinerMenu.add(desertMenu);

        desertMenu.add(new MenuItem("Pasta", "Spaghetti with merinara and sauce.", true, 3.89));

        pancakeHouseMenu.add(new MenuItem("K&B's pancake breakfast", "Pancakes with scrambled eggs and toast", true, 2.99));
        pancakeHouseMenu.add(new MenuItem("Regular pancake breakfast", "Pancakes with fired eggs and sausage", true, 2.99));
        pancakeHouseMenu.add(new MenuItem("Blueberry pancakes", "Pancakes made with fresh blue berries", true, 3.49));

        cafeMenu.add(new MenuItem("Veggie Burger and Air Fries",
			"Veggie burger on a whole wheat bun, lettuce, tomato, and fries",
			true, 3.99));
        cafeMenu.add(new MenuItem("Soup of the day",
			"A cup of the soup of the day, with a side salad",
			false, 3.69));
        
        Waitress waitress= new Waitress(allMenus);
        waitress.printMenu();
    }
}