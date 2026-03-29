package formatter;

public class IndiaFormatter implements IphoneFormatter {

    @Override
    public String format(String phone) {
        return "+91" + phone;
    }
}