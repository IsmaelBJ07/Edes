public class Invoice {

    private int invoiceNumber;
    private String customerName;
    private double subtotal;
    private double tax;

    public Invoice(int invoiceNumber, String customerName, double subtotal) {
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
        this.subtotal = subtotal;
        recalculateTax();
    }

    public void printInvoiceSummary() {
        printHeader();
        printAmounts();
        printTaxDetails();
    }

    private void printHeader() {
        System.out.println("Invoice Details:");
        System.out.println(String.format("Invoice Number: %d", invoiceNumber));
        System.out.println(String.format("Customer Name: %s", customerName));
    }

    private void printAmounts() {
        System.out.println(String.format("Subtotal: %.2f", subtotal));
        System.out.println(String.format("Tax: %.2f", tax));
    }

    private void printTaxDetails() {
        System.out.println(String.format("Total with Tax: %.2f", getTotalAmountWithTax()));
    }

    public double getTotalAmountWithTax() {
        return subtotal + tax;
    }

    public void updateCustomerName(String newName) {
        customerName = newName;
    }

    public void applyDiscountAndUpdateTax(double discountPercentage) {
        subtotal -= subtotal * discountPercentage / 100;
        recalculateTax();
    }

    public void printDiscountDetails() {
        System.out.println(String.format("Subtotal After Discount: %.2f", subtotal));
        System.out.println(String.format("New Tax Amount: %.2f", tax));
        System.out.println(String.format("Total After Discount: %.2f", getTotalAmountWithTax()));
    }

    private void recalculateTax() {
        tax = subtotal * 0.15;
    }
}
