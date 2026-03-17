package com.kms.primeira_api.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Getter
public class Email {
    private String email;

    Email(String email) {
        if(!isValidEmail(email)) throw new IllegalArgumentException("Invalid Email Address");
        this.email = email;
    }

    public static boolean isValidEmail(String email) {
        Pattern pattern = Pattern.compile(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );

        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public void setEmail(String email) {
        if(!isValidEmail(email)) throw new IllegalArgumentException("Invalid Email Address");
        this.email = email;
    }
}
