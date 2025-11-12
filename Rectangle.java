public class Rectangle {
    double length;
    double width;

    public double calculatearea() {
        double area = length * width;
        return area;
    }

    public void display() {
        length = 15;
        width = 12;
        System.out.println("langeure " + length);
        System.out.println("width " + width);
        System.out.println("area " + calculatearea());
    }


    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.display();
    }
}
