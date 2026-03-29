public class Department extends University {
    String deptName;

    public Department(String deptName) {
        this.deptName = deptName;
    }

    public void display() {
        super.display();
        System.out.println("Department: " + deptName);
    }
}
