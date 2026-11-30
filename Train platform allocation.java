class Platform {
    int platformNumber;

    Platform(int platformNumber) {
        this.platformNumber = platformNumber;
    }

    void allocate(String train) {
        System.out.println(train + " is allocated to Platform " + platformNumber);
    }

    public static void main(String[] args) {
        Platform p = new Platform(3);
        p.allocate("Express Train");
    }
}
