package formatter;

public class USFormatter implements IphoneFormatter {

    @Override
    public String format(String phone) {
        return "+1(" + phone.substring(0,3) + ") "
                + phone.substring(3,6) + "-" + phone.substring(6);
    }
}