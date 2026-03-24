
public class Product {
	
	Product(){
		
		System.out.println("Hello There!!");
		
	}
	
   Product(int a){
	   
	   System.out.println(a);
		
	}
   Product(double b){
	   
	   System.out.println(b);
	
   }
   Product(int c, String s){
	   
	   System.out.println(c + s);
	
   }
   
   public static void main(String[] args) {
	
	   new Product();
	   Product p1 = new Product(10);
	   Product p2 = new Product(18,"Virat");
	   Product p3 = new Product(150.6);
	      
}

}
