package src2;

public class MainAbstractFactory {
    public static void main(String[] args) {
        PhoneStoreFactory appleFactory = new AppleStoreFactory();
        Phone iphone = appleFactory.createPhone();
        Accessory iphoneCase = appleFactory.createAccessory();
        iphone.getDetails();
        iphoneCase.getAccessory();

        PhoneStoreFactory samsungFactory = new SamsungStoreFactory();
        Phone galaxy = samsungFactory.createPhone();
        Accessory galaxyCase = samsungFactory.createAccessory();
        galaxy.getDetails();
        galaxyCase.getAccessory();
    }
}
