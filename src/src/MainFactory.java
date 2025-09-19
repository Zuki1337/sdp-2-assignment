package src;

public class MainFactory {
    public static void main(String[] args) {
        PhoneFactory basicFactory = new BasicPhoneFactory();
        Phone basic = basicFactory.createPhone();
        basic.getDetails();

        PhoneFactory smartFactory = new SmartPhoneFactory();
        Phone smart = smartFactory.createPhone();
        smart.getDetails();
    }
}