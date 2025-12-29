public class SmartPhone extends Device implements Connectable, Chargeable {

    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("SmartPhone " + name + " bật nguồn");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartPhone " + name + " tắt nguồn");
    }

    @Override
    public void connectWifi() {
        System.out.println("SmartPhone " + name + " kết nối WiFi");
    }

    @Override
    public void charge() {
        System.out.println("SmartPhone " + name + " đang sạc pin");
    }
}
