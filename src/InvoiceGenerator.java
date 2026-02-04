public class InvoiceGenerator {
    public static void main(String[] args){
        StringBuilder invoice = new StringBuilder("-----online store Invoice----");

        invoice.append("Item: Laptop | Price: 50000\n");
        invoice.append("tem: Mouse | Price: 1500\n");

        invoice.insert(0,"CONFIDENTIAL");

        int start = invoice.indexOf("Laptop");
        invoice.replace(start,start + 6,"Macbook Pro");

        String finalInvoice = invoice.toString();
        System.out.println(finalInvoice);
    }
}
