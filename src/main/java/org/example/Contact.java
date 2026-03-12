package org.example;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;

public abstract class Contact {

    private String phoneNumber;

    public Contact(String phoneNumber){
        setPhoneNumber(phoneNumber);
    }

    public abstract String toString();

    public abstract String getName();

    public abstract boolean isValidName(String name);

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        boolean good = isValidNumber(phoneNumber);
        if (good){
            this.phoneNumber = phoneNumber;
        }else {
            throw new IllegalArgumentException("Bad number");
        }
    }

    private boolean isValidNumber(String number) {
        String regex ="\\+?(\\([0-9A-Za-z]+\\)|[0-9A-Za-z]+)([\\s-](\\([0-9A-Za-z]{2,}\\)|[0-9A-Za-z]{2,}))*";

        boolean match= Pattern.matches(regex,number);
        long openParens = number.chars().filter(ch -> ch == '(').count();
        long closeParens = number.chars().filter(ch -> ch == ')').count();
        if (openParens > 1 || closeParens > 1 || openParens != closeParens) {
            return false;
        }

        return match;
    }

}
