package src2;

public class AppleStoreFactory implements PhoneStoreFactory {
    @Override
    public Phone createPhone() {
        return new IPhone();
    }

    @Override
    public Accessory createAccessory() {
        return new IPhoneCase();
    }
}