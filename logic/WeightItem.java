package logic;

public class WeightItem extends  Item{
    private double weight;
    public WeightItem(String name, double unitPrice){
        setName(name);
        setUnitPrice(unitPrice);
        this.weight = scale();
    }
    @Override
    public double cost(){
        return  weight*unitPrice;
    }
    public String toString(){
        return  "WeightItem :" + this.name +" "+this.weight+" "+this.unitPrice+" "+cost();
    }
    public double scale(){
        double min = 0.01,max=4.00;
        return (Math.random() * (max-min+1))+min;
    }
    public double getWeight(){return this.weight;}
    public void setWeight(double weight){this.weight  = Math.max(weight,0);}
}
