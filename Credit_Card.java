package ABSTRACT_CLASSES;
interface Payment {
    void processPayment();
}
class Credit_Card implements Payment {
    public void processPayment() {
        System.out.println("Payment processed via Credit Card");
    }
}
class PayPal implements Payment {
    public void processPayment() {
        System.out.println("Payment processed via PayPal");
    }
}
class BankTransfer implements Payment {
    public void processPayment() {
        System.out.println("Payment processed via Bank Transfer");
    }
}
class Main1 {
    public static void main(String[] args) {
        Payment p;
        p = new Credit_Card();
        p.processPayment();
        p = new PayPal();
        p.processPayment();
        p = new BankTransfer();
        p.processPayment();
    }
}