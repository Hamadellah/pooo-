public class product {
    int id ;
    String name ;
    double price  ;
    public void displayproduct(){
        id = 101;
        name = "laptop";
        price = 8500.0;
        System.out.println("id "+id);
        System.out.println("name "+name);
        System.out.println("price "+price);
    }
    public static void main(String[] args) {
        product p = new product();
        p.displayproduct();

    }
}
