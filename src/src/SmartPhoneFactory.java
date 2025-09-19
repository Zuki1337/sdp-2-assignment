package src;

public class SmartPhoneFactory implements PhoneFactory {
    @Override
    public Phone createPhone() {
        return new SmartPhone();
    }
}