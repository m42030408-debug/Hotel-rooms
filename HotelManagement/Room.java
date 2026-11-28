
class Room {
    private int number;
    private double price;

    public Room(int number, double price) {
        this.number = number;
        setPrice(price);
    }

    public void setPrice(double price) {
        if (price > 0)
            this.price = price;
    }

    public double calcTotal(int nights) {
        return price * nights;
    }

    public double calcTotal(int nights, double discount) {
        return (price * nights) - discount;
    }

    public void showInfo() {
        System.out.println("Room #" + number + " | Price: " + price);
    }
}
