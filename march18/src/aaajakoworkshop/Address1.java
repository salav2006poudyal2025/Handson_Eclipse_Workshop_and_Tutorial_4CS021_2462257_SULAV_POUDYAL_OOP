package aaajakoworkshop;

public class Address1 {
	public static void main(String[] args) {
		Address addr=new Address();
		addr.setCity("ktm");
		addr.setAddress("nepal");
		addr.setZipcode(977);
		
		System.out.println("city: "+addr.getCity());
		System.out.println("address: "+addr.getAddress());
		System.out.println("zipcode: "+addr.getZipcode());
	}
}
