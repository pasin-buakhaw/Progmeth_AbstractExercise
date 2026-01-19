package logic;

import java.util.ArrayList;
import java.util.Random;

public class ShoppingCart {
	private int requiredUnitItems;
	private int requiredWeightItems;
	private int discount; // in percentage 1 - 100;
	
	private ArrayList<Item> items;
	
	public ShoppingCart() {
		// TODO Auto-generated constructor stub
		Random random = new Random();
		requiredUnitItems = 1 + random.nextInt(3);
		requiredWeightItems = 1 + random.nextInt(3);
		discount = 20;
		items = new ArrayList<Item>();
	}

	public void addItem(Item item)
	{
		if(item instanceof  UnitItem){
			if(((UnitItem) item).getAmount() <= 0 || item.getUnitPrice() <=0 ) {
				System.out.println("Unable to add. Price should be more than $0");
			}else{
				items.add(item);
			}
		}else if(item instanceof  WeightItem){
			if(item.getUnitPrice() <= 0){
				System.out.println("Unable to add. Price should be more than $0");
			}else{
				items.add(item);
			}
		}

		//items.add(item);
	}
	
	public double checkOut(){
		//fill code
		double sum =0;
		for(Item i : items){
			sum += i.cost();
		}
		if(sum >0){
			return  sum;
		}else{
		return 0;}
		}

	
	public boolean isDiscounted(){
		int unit = 0,weight=0;
		//fill code
		for(Item i : items){
			if(i instanceof  UnitItem){unit++;}
			if(i instanceof  WeightItem){weight++;}
		}
        return unit >= 3 && weight >= 3;
    }

	//getter
	public  int getRequiredUnitItems(){return this.requiredUnitItems;}
	public  int getRequiredWeightItems(){return this.requiredUnitItems;}
	public  int getDiscount(){return  this.discount;}
	public  ArrayList<Item> getItems(){return this.items;}

}
