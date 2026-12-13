package oops.encapsulation;

// [added] Demonstrates encapsulated password validation (rejects weak/old passwords, accepts strong ones)
public class EncapsulationMain3 {
    public static void main(String[] args) {
        System.out.println("Testing Encapsulation3 password validation:"); // [added]
        Encapsulation3 password1=new Encapsulation3("124");
        password1.newPass("124");
        password1.newPass("123");
        password1.newPass("StrongPASSWORD1@");

    }
}
