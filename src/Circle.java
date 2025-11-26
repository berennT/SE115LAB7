//scenario 0:
public class Circle {
    private Point center;
    private float r;
    public Circle(){
        Point center=new Point();
        center.setX(0);
        center.setY(0);
        r=0;
    }
    public Circle(Point c, float R){
        r=R;
        center=c;
    }
    public Point getCenter(){
        return center;
    }
    public void setCenter(Point a){
        center=a;
    }
    public float getR(){
        return r;
    }
    public void setR(float a){
        r=a;
    }

}
