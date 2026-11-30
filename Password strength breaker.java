class Password {
    String password;

    Password(String password) {
        this.password = password;
    }

    void checkStrength() {
        boolean digit = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c))
                digit = true;
        }

        if (password.length() >= 8 && digit)
            System.out.println("Strong Password");
        else
            System.out.println("Weak Password");
    }

    public static void main(String[] args) {
        Password p = new Password("Python123");
        p.checkStrength();
    }
}
