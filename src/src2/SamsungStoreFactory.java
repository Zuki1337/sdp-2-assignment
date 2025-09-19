package src2;

public class SamsungStoreFactory implements PhoneStoreFactory {
    @Override
    public Phone createPhone() {
        return new GalaxyPhone();
    }

    @Override
    public Accessory createAccessory() {
        return new GalaxyCase();
    }
}
