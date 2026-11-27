public class Transaksi {
    private double deposit;
    public Transaksi (double deposit){
        this.deposit = deposit;
    }

    public double getDeposit() {
        return deposit;
    }

    protected void setDeposit(double deposit){
        this.deposit = deposit;
    }
}
