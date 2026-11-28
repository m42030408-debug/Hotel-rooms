
class VIPRoom extends Room {
    private double extraFee;

    public VIPRoom(int number, double price, double extraFee) {
        super(number, price);
        this.extraFee = extraFee;
    }

    @Override
    public double calcTotal(int nights) {
        return super.calcTotal(nights) + extraFee;
    }
}
