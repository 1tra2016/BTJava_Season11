public class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Television " + name + " bật nguồn");
    }

    @Override
    public void turnOff() {
        System.out.println("Television " + name + " tắt nguồn");
    }

    @Override
    public void connectWifi() {
        System.out.println("Television " + name + " kết nối WiFi");
    }
}
