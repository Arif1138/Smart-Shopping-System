package ShoppingMallSimulator;

public class Vegetable extends Food implements Washable,Vegan{

	public Vegetable() {
		this(10.0);
	}
	public Vegetable(double basePrice) {
		setBasePrice(basePrice);
	}

	@Override
	public void madeOf() {
		System.out.println("It is mde only of vegetables.");
		
	}

	@Override
	public void howToWash() {
		System.out.println("Wash Vegetable with warm water.");
		
	}

	@Override
	public double calculatePrice() {
		// TODO Auto-generated method stub
		return getBasePrice()*(1+getVat())*1.25;
	}

}
