package ShoppingMallSimulator;

public class Test {

	public static void main(String[] args) {
		
		ShoppingMall shoppingMall = new ShoppingMall();
		shoppingMall.addDairy();
		shoppingMall.addFruit();
		shoppingMall.addTop();
		shoppingMall.addTrousers();
		shoppingMall.addUnderware();
		shoppingMall.addVegetable();
		shoppingMall.addTop(100);
		printContent();
		printWashingInstructions();
		shoppingMall.bill();
	}
	
	public static void printContent() {
		for(Item I : ShoppingMall.getItems()) {
		
			if(I instanceof Vegan) {
				((Vegan) I).madeOf();
			}
		}
	}
	public static void printWashingInstructions() {
		for(Item I : ShoppingMall.getItems()) {
			
			if(I instanceof Washable) {
				((Washable) I).howToWash();
			}
		}
	}

}
