public class PasswordValidate {

    public static void main(String[] args) {
        String pass = "Password1!";

        if (valPassword(pass)) {
            System.out.println("Valid password");
            System.out.println("Strength: " + checkStrength(pass));
        } else {
            System.out.println("Invalid password");
        }
    }

    static boolean valPassword(String password) {
        if (password.length() > 7) {
            if (checkPass(password)) {
                return true;
            } else {
                return false;
            }
        } else {
            System.out.println("Too small");
            return false;
        }
    }

    static boolean checkPass(String password) {
        boolean hasNum = false, hasCap = false, hasLow = false;
        char c;
        for (int i = 0; i < password.length(); i++) {
            c = password.charAt(i);
            if (Character.isDigit(c)) {
                hasNum = true;
            } else if (Character.isUpperCase(c)) {
                hasCap = true;
            } else if (Character.isLowerCase(c)) {
                hasLow = true;
            }
            if (hasNum && hasCap && hasLow) {
                return true;
            }
        }
        return false;
    }

    static String checkStrength(String password) {
        int score = 0;

        if (password.length() > 7)  score++;
        if (password.length() > 11) score++;

        boolean hasNum = false, hasCap = false, hasLow = false, hasSpecial = false;
        String specialChars = "!@#$%^&*()";
        char c;

        for (int i = 0; i < password.length(); i++) {
            c = password.charAt(i);
            if (Character.isDigit(c))              hasNum = true;
            else if (Character.isUpperCase(c))     hasCap = true;
            else if (Character.isLowerCase(c))     hasLow = true;
            else if (specialChars.indexOf(c) >= 0) hasSpecial = true;
        }

        if (hasNum)     score++;
        if (hasCap)     score++;
        if (hasLow)     score++;
        if (hasSpecial) score++;

        if (score <= 2)      return "Weak";
        else if (score <= 4) return "Medium";
        else                 return "Strong";

    }

}



