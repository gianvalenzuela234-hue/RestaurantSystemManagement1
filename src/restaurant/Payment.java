
package restaurant;

public class Payment {

    private double totalAmount;
    private double amountPaid;
    private double change;

    public Payment(double totalAmount, double amountPaid) {

        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;

        this.change = amountPaid - totalAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getChange() {
        return change;
    }

    public boolean isSuccessful() {
        return amountPaid >= totalAmount;
    }
}
