public class student {
    String name ;
    int age ;
    int grade ;

    public void displayInfo(){
        name = "othmane ";
        age =18;
        grade =19;
        System.out.println("name "+name);
        System.out.println("age "+age);
        System.out.println("grade "+grade);

    }

    public static void main(String[] args) {
        student s = new student();
        s.displayInfo();

    }
}
