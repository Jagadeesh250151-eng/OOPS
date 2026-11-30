class Vehicle {
    int kilometers;

    Vehicle(int kilometers) {
        this.kilometers = kilometers;
    }

    void serviceStatus() {
        if (kilometers >= 5000)
            System.out.println("Service Required");
        else
            System.out.println("No Service Required");
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle(6000);
        v.serviceStatus();
    }
}
