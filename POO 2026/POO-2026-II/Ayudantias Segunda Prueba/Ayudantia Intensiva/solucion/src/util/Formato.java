package util;

import java.util.Locale;

public class Formato {

    private Formato() {
    }

    public static String dinero(int monto) {
        return "$" + String.format(Locale.US, "%,d", monto).replace(',', '.');
    }
}
