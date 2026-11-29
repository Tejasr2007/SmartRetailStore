
package model;

public class Admin extends User {

    public Admin(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Store Admin");
        System.out.println("Name: " + userName);
    }
}
