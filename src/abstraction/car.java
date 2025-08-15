package abstraction;

public class  car  extends vehicle {
    private int noOfdoor;

   public car(){
       super(4);
    }

    @Override
    public void makeStartsound() {
        System.out.println("vrooom");
    }
}
