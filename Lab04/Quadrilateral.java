package Lab04;
public class Quadrilateral extends Figure {
    private Point a;
    private Point b;
    private Point c;
    private Point d;
    public Quadrilateral(
            Point a,
            Point b,
            Point c,
            Point d
    ) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }
    @Override
    public double area() {
        double area1 =
                Math.abs(
                        a.getX() * (b.getY() - c.getY()) +
                        b.getX() * (c.getY() - a.getY()) +
                        c.getX() * (a.getY() - b.getY())
                ) / 2.0;
        double area2 =
                Math.abs(
                        a.getX() * (c.getY() - d.getY()) +
                        c.getX() * (d.getY() - a.getY()) +
                        d.getX() * (a.getY() - c.getY())
                ) / 2.0;
        return area1 + area2;
    }
    @Override
    public Point centroid() {
        double x =
                (
                        a.getX() +
                        b.getX() +
                        c.getX() +
                        d.getX()
                ) / 4;
        double y =
                (
                        a.getY() +
                        b.getY() +
                        c.getY() +
                        d.getY()
                ) / 4;
        return new Point(x, y);
    }
    @Override
    public String toString() {
        return
                "Quadrilateral[" +
                a + " " +
                b + " " +
                c + " " +
                d + "]";
    }
}