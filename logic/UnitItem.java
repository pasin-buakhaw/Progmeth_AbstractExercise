package logic;

public class UnitItem extends Item{
    private  int amount;

    @Override
    public  double cost(){
        return unitPrice * amount;
    }
    public UnitItem(String name, double unitPrice, int amount){
        setName(name);
        setUnitPrice(unitPrice);
        setAmount(amount);
    }
    public int getAmount(){return this.amount;}
    public void setAmount(int amount){this.amount = Math.max(amount,0);}

    public String toString(){
        return  "UnitItem : " + this.name +" "+ this.amount + " "+ this.unitPrice + " "+ cost();
    }
}
