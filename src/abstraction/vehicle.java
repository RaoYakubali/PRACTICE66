package abstraction;

public abstract class vehicle  implements Transport{
    private int noOftires;

    public abstract void makeStartsound();

    @Override
    public void getSetgo() {
        System.out.println("going to place");
    }

    public int getNoOftires() {

        return noOftires;
    }

    public void setNoOftires(int noOftires) {
        this.noOftires = noOftires;
    }

    public vehicle(int noOftires) {
        this.noOftires = noOftires;
    }

    public void commute() {
        System.out.println("going to...");
    }


}



