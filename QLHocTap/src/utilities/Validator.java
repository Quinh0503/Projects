package utilities;

import com.toedter.calendar.JDateChooser;
import java.util.regex.Pattern;
import javax.swing.JComboBox;
import javax.swing.JTextField;

public class Validator {
    private static final Pattern PHONE_PATTERN = Pattern.compile("^0[0-9]{9}$");
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );

    private Validator() {
    }

    public static boolean isTextEmpty(JTextField field) {
        return field.getText().trim().isEmpty();
    }

    public static boolean isComboSelected(JComboBox<?> combo) {
        return combo.getSelectedIndex() == -1;
    }

    public static boolean isDateInvalid(JDateChooser chooser) {
        java.util.Date selectedDate = chooser.getDate();
        return selectedDate == null || selectedDate.after(new java.util.Date());
    }

    public static boolean isPhoneInvalid(JTextField field) {
        return !PHONE_PATTERN.matcher(field.getText().trim()).matches();
    }

    public static boolean isEmailInvalid(JTextField field) {
        return !EMAIL_PATTERN.matcher(field.getText().trim()).matches();
    }
}
