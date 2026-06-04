package aajakoworkshop;

class Parent {
//    private String privateVariable = "Private Variable";
    protected String protectedVariable = "Protected Variable";
    public String publicVariable = "Public Variable";
}

public class Child extends Parent {
    public void displayVariables() {
//         System.out.println("Private: " + privateVariable); // Not accessible (private)
        System.out.println("Protected: " + protectedVariable); // Accessible (protected)
        System.out.println("Public: " + publicVariable); // Accessible (public)
    }

    public static void main(String[] args) {
        Child child = new Child();
        child.displayVariables();
    }
}

