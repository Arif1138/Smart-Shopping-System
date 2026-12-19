package ShoppingMallSimulator;

import java.util.ArrayList;

public class ShoppingMall {
	
	private static ArrayList<Item> items = new ArrayList<>();

	public static ArrayList<Item> getItems() {
		return items;
	}
	
	public void addDairy() {
		Dairy dairy = new Dairy();
		items.add(dairy);
	}
	public void addFruit() {
		Fruit fruit = new Fruit();
		items.add(fruit);
	}
	public void addTop() {
		Top top = new Top();
		items.add(top);
	}
	public void addTop(double basePrice) {
		Top top = new Top(basePrice);
		items.add(top);
	}
	public void addTrousers() {
		Trousers trouser = new Trousers();
		items.add(trouser);
	}
	public void addUnderware() {
		Underware underware = new Underware();
		items.add(underware);
	}
	public void addVegetable() {
		Vegetable vegetable = new Vegetable();
		items.add(vegetable);
	}
	public void addArbitrary(Item item) {
		items.add(item);
	}
	public double bill() {
		double totalPrice=0.0;
		
		for(Item I : items) {
			totalPrice+=I.calculatePrice();
		}
		return totalPrice;
	}

}
