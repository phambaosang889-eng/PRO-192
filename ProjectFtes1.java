
package projectftes1;
import java.util.*;

    class Product{
        String id;
        String name;
        double price;
        double discount;        
    
    public Product(String id, String name, double price, double discount){
        this.id=id;
        this.name=name;
        this.price=price;
        this.discount=discount;
    }
    double getFinalPrice(){
        return price-(price*discount/100);
    }
    static void storeInfo(){
        System.out.println("Cua hang FunnyCode – FPT University");
        System.out.println("--------Information product--------");
       
    }
    
   
}    
public class ProjectFtes1 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter id product: ");
        String id= sc.nextLine();    
        System.out.print("Enter name product: ");
        String name =sc.nextLine();
        System.out.print("Enter price product: ");
        double price= Double.parseDouble(sc.nextLine());
        System.out.print("Enter discount of product: ");
        double discount=Double.parseDouble(sc.nextLine());
        
        Product p=new Product(id,name,price,discount);
        
        System.out.println();
        
        Product.storeInfo();
        
        System.out.println("ID: " + p.id);
        System.out.println("Name: " + p.name);
        System.out.println("Price: " + p.price);
        System.out.println("Discount: " + p.discount + "%");
        System.out.printf("Finalprice: %g " + p.getFinalPrice());
        

    }
}
