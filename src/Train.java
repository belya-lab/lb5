class Train extends Ticket implements Printable, Cancelable {
    public Train(String name, double price) {
        super(name, price);
    }

    @Override
    public double refundAmount() {
        return price * 0.9;
    }

    @Override
    public void print() {
        System.out.printf("Поезд: %s | Цена: %.2f | Возврат: %.2f%n",
                name, price, refundAmount());
    }
}
