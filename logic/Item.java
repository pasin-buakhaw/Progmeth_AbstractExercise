package logic;

public abstract class Item {
    protected String name;
    protected double unitPrice;

    public  abstract double cost();
    public String getName(){return this.name;}
    public double getUnitPrice(){return  this.unitPrice;}

    public void setName(String name){
        if(name.isEmpty()){this.name = "none";}else{this.name = name;}
    }
    public void setUnitPrice(double unitPrice){
        this.unitPrice = Math.max(unitPrice,0);
    }


}
