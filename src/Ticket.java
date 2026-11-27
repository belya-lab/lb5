abstract class Ticket {
    protected String name;
    protected double price;

    public Ticket(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public abstract double refundAmount();
}
