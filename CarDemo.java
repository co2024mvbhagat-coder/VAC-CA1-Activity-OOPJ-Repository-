/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cardemo;


class car 
{
    private String brand;
    private String model;
    private double price;

    
//       setter methods
    
public void setBrand(String b)
{
this.brand = b;
}

public void setModel(String m)
{
this.model = m;
}

public void setPrice (double p)
{
    this.price = p;
}


//     getter methods

//    return type
 //      |
public String getBrand() 
{
    return(this.brand);
}

public String getModel()
{
    return(this.model);
}

public double getPrice()
{
    return(this.price);
}



public void displayDetails()
{
    System.out.println("(Car details)");
    System.out.println("Brand :" +brand);
    System.out.println("Model :" +model);
    System.out.println("Price :" +price);   
}       

}


public class CarDemo {
        
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        // creating object and defining it
        car c1 = new car();
        c1.setBrand("Toyota");
        c1.setModel("Corolla");
        c1.setPrice(1600000);
        
        car c2 = new car();
        c2.setBrand("Bentley");
        c2.setModel("Continental GT");
        c2.setPrice(329000);
        
        
        
    // Printing Output Commands from here :
     /*   
    // Car 1 details    
    System.out.println("(Car 1 details)");
    System.out.println("Brand :" +c1.getBrand());
    System.out.println("Model :" +c1.getModel());
    System.out.println("Price :" +c1.getPrice());
    
    
    // Car 2 details
    System.out.println("(Car 2 details)");
    System.out.println("Brand :" +c2.getBrand());
    System.out.println("Model :" +c2.getModel());
    System.out.println("Price :" +c2.getPrice());   
 
    */
    c1.displayDetails();
    c2.displayDetails();
    
    
    
    
    
    
    
    
    
    
    }
    
}












