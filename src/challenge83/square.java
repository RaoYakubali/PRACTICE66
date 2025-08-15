package challenge83;

public class square extends shape {
    public double sideInCms;

    public square(double side) {
        this.sideInCms = side;

    }

    public double getSide() {
        return sideInCms;
    }

    @Override
    public double calculateArea() {
        return sideInCms*sideInCms;
    }
}