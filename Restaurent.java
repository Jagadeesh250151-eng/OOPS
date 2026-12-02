class Restaurant {
    int tables;

    Restaurant(int tables) {
        this.tables = tables;
    }

    void reserve() {
        if (tables > 0) {
            tables--;
            System.out.println("Table Reserved");
        } else {
            System.out.println("No Tables Available");
        }
    }

    public static void main(String[] args) {
        Restaurant r = new Restaurant(5);
        r.reserve();
        System.out.println("Available Tables: " + r.tables);
    }
}
