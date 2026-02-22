public class Circle {
    int r;
    double pi = 3.14;

    Circle() {
        r = 1;
    }
    Circle(int r){
        this.r = r;
    }
    double area() {
        return pi*(Math.pow(r,2));
    }
    double circumference() {
        return 2*pi*r;
    }
    void display() {
        System.out.println("Circle: ");
        System.out.println("Radius: "+r);
        System.out.println("Area =  " + area());
        System.out.println("Circumference = " + circumference());
    }
}
