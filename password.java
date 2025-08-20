package project;

import java.io.Console;
import java.util.Scanner;

public class password {

    String value;
    int length;

    public password(String s) {
        value = s;
        length = s.length();
    }

    public int charType(char c) {
        if (c >= 'A' && c <= 'Z')
            return 1;
        else if (c >= 'a' && c <= 'z')
            return 2;
        else if (c >= '0' && c <= '9')
            return 3;
        else
            return 4;
    }

    public int passwordStrength() {
        boolean usedUpper = false, usedLower = false, usedNum = false, usedSym = false;
        int score = 0;

        for (int i = 0; i < value.length(); i++) {
            int type = charType(value.charAt(i));
            if (type == 1) usedUpper = true;
            if (type == 2) usedLower = true;
            if (type == 3) usedNum = true;
            if (type == 4) usedSym = true;
        }

        if (usedUpper) score++;
        if (usedLower) score++;
        if (usedNum) score++;
        if (usedSym) score++;

        if (value.length() >= 8) score++;
        if (value.length() >= 16) score++;

        return score;
    }

    public String calculateScore() {
        int score = passwordStrength();
        if (score == 6)
            return "\u001B[32mThis is a very good password :D\u001B[0m";
        else if (score >= 4)
            return "\u001B[32mThis is a good password :) but you can still do better\u001B[0m";
        else if (score >= 3)
            return "\u001B[33mThis is a medium password :/ try making it better\u001B[0m";
        else
            return "\u001B[31mThis is a weak password :( definitely find a new one\u001B[0m";
    }

    public void showDetailedFeedback() {
        boolean usedUpper = value.matches(".*[A-Z].*");
        boolean usedLower = value.matches(".*[a-z].*");
        boolean usedNum = value.matches(".*[0-9].*");
        boolean usedSym = value.matches(".*[^A-Za-z0-9].*");

        typeWriter("\n--- Detailed Feedback ---", 20);
        System.out.println();
        if (!usedUpper) System.out.println("❌ Add at least one uppercase letter.");
        else System.out.println("✅ Has uppercase letters.");
        if (!usedLower) System.out.println("❌ Add at least one lowercase letter.");
        else System.out.println("✅ Has lowercase letters.");
        if (!usedNum) System.out.println("❌ Add at least one number.");
        else System.out.println("✅ Has numbers.");
        if (!usedSym) System.out.println("❌ Add at least one symbol.");
        else System.out.println("✅ Has symbols.");
        if (value.length() < 8) System.out.println("❌ Password too short, use at least 8 characters.");
        else System.out.println("✅ Length is good.");
    }

    public void showStrengthBar() {
        int score = passwordStrength();
        System.out.print("\nPassword Strength: [");
        for (int i = 0; i < 6; i++) {
            sleep(200); // animate filling
            if (i < score) System.out.print("\u001B[32m█\u001B[0m");
            else System.out.print("-");
        }
        System.out.println("] (" + score + "/6)");
    }

    public void estimateCrackTime() {
        int score = passwordStrength();
        String time;
        switch (score) {
            case 6: time = "Billions of years"; break;
            case 5: time = "Millions of years"; break;
            case 4: time = "Months"; break;
            case 3: time = "Days"; break;
            case 2: time = "Hours"; break;
            default: time = "Instantly";
        }
        typeWriter("⏳ Estimated crack time: " + time, 20);
    }

    public void suggestImprovements() {
        typeWriter("\n--- Suggestions ---", 20);
        System.out.println();
        if (value.length() < 16) System.out.println("🔹 Use at least 16 characters for better security.");
        if (!value.matches(".*[A-Z].*")) System.out.println("🔹 Add some uppercase letters.");
        if (!value.matches(".*[a-z].*")) System.out.println("🔹 Add some lowercase letters.");
        if (!value.matches(".*[0-9].*")) System.out.println("🔹 Add some numbers.");
        if (!value.matches(".*[^A-Za-z0-9].*")) System.out.println("🔹 Add some special symbols like !@#$%");
    }

    public static void typeWriter(String text, int delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            sleep(delay);
        }
        System.out.println();
    }

    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public String toString() {
        return value;
    }

    public static void main(String[] args) {
        Console console = System.console();
        String input;

        typeWriter("🔐 Welcome to the Animated Password Strength Checker!", 30);
        typeWriter("Please enter your password...", 30);

        if (console != null) {
            char[] pwdArray = console.readPassword("> ");
            input = new String(pwdArray);
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("> ");
            input = sc.nextLine();
            sc.close();
        }

        typeWriter("\nAnalyzing password", 40);
        for (int i = 0; i < 3; i++) {
            System.out.print(".");
            sleep(500);
        }
        System.out.println();

        password pwd = new password(input);

        pwd.showStrengthBar();
        System.out.println("Feedback: " + pwd.calculateScore());
        pwd.showDetailedFeedback();
        pwd.estimateCrackTime();
        pwd.suggestImprovements();
    }
}
