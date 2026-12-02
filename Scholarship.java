class Scholarship {
    int marks, income;

    Scholarship(int marks, int income) {
        this.marks = marks;
        this.income = income;
    }

    void check() {
        if (marks >= 85 && income <= 200000)
            System.out.println("Scholarship Eligible");
        else
            System.out.println("Not Eligible");
    }

    public static void main(String[] args) {
        Scholarship s = new Scholarship(90, 150000);
        s.check();
    }
}
