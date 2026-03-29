package formatter;

public class FormatterFactory {

    public static IphoneFormatter getFormatter(String country) {

        if (country.equalsIgnoreCase("India")) {
            return new IndiaFormatter();
        } else if (country.equalsIgnoreCase("US")) {
            return new USFormatter();
        } else {
            throw new RuntimeException("Invalid country");
        }
    }
}