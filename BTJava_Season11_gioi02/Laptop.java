public class Laptop extends Device implements Connectable, Chargeable {

    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Laptop " + name + " bật nguồn");
    }

    @Override
    public void turnOff() {
        System.out.println("Laptop " + name + " tắt nguồn");
    }

    @Override
    public void connectWifi() {
        System.out.println("Laptop " + name + " kết nối WiFi");
    }

    @Override
    public void charge() {
        System.out.println("Laptop " + name + " đang sạc pin");
    }
}
