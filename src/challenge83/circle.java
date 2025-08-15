package challenge83;

public class circle extends shape {
    public double radiusIncms;


    public double getRadiusIncms() {
        return radiusIncms;
    }

    public circle(double radiusIncms){
        this.radiusIncms = radiusIncms;

    }

    @Override
    public double calculateArea() {
        return Math.PI*Math.pow(radiusIncms,2);
    }
}


