public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        DisplayDevice displayDevice = new DisplayDevice();
        MobileDevice mobileDevice = new MobileDevice();

        weatherStation.attach(displayDevice);
        weatherStation.attach(mobileDevice);

        weatherStation.setTemperature(5);

        weatherStation.detach(displayDevice);
        weatherStation.setTemperature(10);
    }
}
