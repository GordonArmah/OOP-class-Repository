
//Date of the class 
//Author of the class
//Purpose of the class


public class CafeCalculator 
{public static void main(String[] args) {
    
    int Sandwiches= 2;
    int drinks=3;
    double drinkprice =7.25;
    double sandwhichprice = 15.50;
    
    double Total_before_tax = (Sandwiches * sandwhichprice) + (drinks * drinkprice);

    double tax_amount = Total_before_tax * 0.05; 

    double Final_amount = Total_before_tax + tax_amount;
    

    System.out.println("Number of sandwiches ordered:"+ Sandwiches);

    System.out.println("Number of drinks orfered:"+ drinks);

    System.out.println("Subtotal:" + Total_before_tax);

    System.out.println("Tax :" + tax_amount);

    System.out.println("Final Bill:"+ Final_amount);
}
    
}
