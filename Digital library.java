class Membership {
    int books;

    Membership(int books) {
        this.books = books;
    }

    void checkLimit() {
        if (books <= 5)
            System.out.println("Membership Valid");
        else
            System.out.println("Book Limit Exceeded");
    }

    public static void main(String[] args) {
        Membership m = new Membership(4);
        m.checkLimit();
    }
}
