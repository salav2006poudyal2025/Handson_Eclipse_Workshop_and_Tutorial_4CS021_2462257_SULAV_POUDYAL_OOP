package GharMaGarniRe;

public class Person {
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String contactNumber;

public Person(String firstName, String middleName, String lastName, String address, String contactNumber) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public Person() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "Person Details:\n" + "Name: " + firstName + " " + middleName + " " + lastName + "\n" + "Address: " + address + "\n" + "Contact: " + contactNumber;
    }

public static void main(String[] args) {
        Person person1 = new Person("Sulav", "Kumar", "Poudyal", "Kathmandu, Nepal", "9800000000");
        System.out.println("Initialized using Constructor:\n" + person1);
        System.out.println();

        Person person2 = new Person();
        person2.setFirstName("Aayush");
        person2.setMiddleName("R.");
        person2.setLastName("Shrestha");
        person2.setAddress("Lalitpur, Nepal");
        person2.setContactNumber("9811111111");
        System.out.println("Initialized using Setters:\n" + person2);
    }
}
