package ShoppingMallSimulator;

public class Top extends Clothing{
	
	
	

	public Top() {
		this(20.0);
	}
	public Top(double basePrice) {
		setBasePrice(basePrice);
	}

	@Override
	public void howToWash() {
		System.out.println("Wash Top at 40 degrees.");
		
	}

	@Override
	public double calculatePrice() {
		// TODO Auto-generated method stub
		return getBasePrice() * (1 + getVat()) * 1.20;
	}

}
