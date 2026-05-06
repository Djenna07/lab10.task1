package org.example;

import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

public class EmailValidatorTest {

    @Test
    public void testEmailValidation() {

        String regex =
                "^[A-Za-z0-9+_.-]+@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,}$";

        Pattern pattern = Pattern.compile(regex);

        // VALID EMAILS
        Matcher matcher1 =
                pattern.matcher("test@example.com");

        Matcher matcher2 =
                pattern.matcher("test@stu.vistula.edu.pl");

        assertTrue(matcher1.matches());
        assertTrue(matcher2.matches());

        // INVALID EMAILS
        Matcher matcher3 =
                pattern.matcher("test@examplecom");

        Matcher matcher4 =
                pattern.matcher("test@vistula..pl");

        assertFalse(matcher3.matches());
        assertFalse(matcher4.matches());
    }
}