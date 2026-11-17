/* TUT4 Activity:2 Task:9 -
A PhysicalProduct IS-A Product because
Line 2: name one other class a shop system mighthave that would NOT pass this test, and say why.
 */
package uk.ac.westminster.products_api;

//TUT4 Activity:2 Task:7 - Create class and declare fields.
public class PhysicalProduct extends Product implements Discountable {
    private double weightKg;
    private String dimensions;

    private double discountedPrice;


    //TUT4 Activity:2 Task:8 - Create constructors & getters
    public PhysicalProduct(){}

    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg() {return weightKg;}
    public String getDimensions() {return dimensions;}

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + weightKg + "kg"
                + " | Dimensions: " + dimensions+ "cm";
    }

    //TUT5 Activity:4 Task:15 - Implement discountable in PhysicalProduct
    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1-capped);
    }
    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

}
