public class circle {
    double π;
    double  raduse ;
    public circle() {
        π=3.14159;
        raduse=3;

    }
    public circle(double π ,double raduse){
        this.raduse=raduse;
        this.π=π;


    }
    public double getaria(){
        double area = π*(raduse*raduse);
        return area;
    }
    public double gitcircumference(){
        double git = 2*π*raduse;
        return git;

    }
    public void display(){
        System.out.println("le area est "+getaria());
        System.out.println("le circumference "+gitcircumference());

    }
    public static void main(String[] args) {
        circle c = new circle();
        c.display();
    }
}
