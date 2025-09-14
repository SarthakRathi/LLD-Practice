public class DisplayDevice implements Observer {
    @Override
    public void update(float temp) {
        System.out.println("Temperature on DisplayDevice: " + temp);
    }
}

