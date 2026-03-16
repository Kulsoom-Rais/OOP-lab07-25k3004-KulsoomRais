class Shape{
   public void area(){
       System.out.println("Different shapes have different areas");
   }
}
class Circle extends Shape{
    double r= 2.0;
    @Override
    public void area(){
       double area= Math.PI*r*r;
       System.out.println("Area of the circle is " +area);
    }
}
class Rectangle extends Shape{
    double l= 4.0;
    double b = 2.0;
    @Override
    public void area(){
        double area= l*b;
        System.out.println("Area of the Rectangle is " +area);
    }
}
class Triangle extends Shape{
    double b= 2.0;
    double h = 5.0;
    @Override
    public void area(){
        double area= 0.5*b*h;
        System.out.println("Area of the Triangle is " +area);
    }
}

public class DynamicBinding {
    public static void main(String[] args){
        Shape c = new Circle();
        Shape r = new Rectangle();
        Shape t = new Triangle();
        c.area();
        r.area();
        t.area();
    }

}
