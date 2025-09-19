package src;

public class BasicPhoneFactory implements PhoneFactory {
    @Override
    public Phone createPhone() {
        return new BasicPhone();
    }
}