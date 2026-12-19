package ShoppingMallSimulator;

public class Underware extends Clothing {

	public Underware() {
		this(30.0);
	}
	public Underware(double basePrice) {
		setBasePrice(basePrice);
	}

	@Override
	public void howToWash() {
		System.out.println("Wash Underware at 60 degrees.");
		
	}

	@Override
	public double calculatePrice() {
		// TODO Auto-generated method stub
		return getBasePrice()*(1+getVat())*1.45;
	}

}
