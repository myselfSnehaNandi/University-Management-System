import java.sql.*;
public class StudentDAO {

    // ADD STUDENT
  public static void addStudentDB(int id, String name, double marks) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, marks);

            ps.executeUpdate();
            System.out.println("Student added to database!");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY STUDENTS
    public static void displayStudentsDB() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    ", Name: " + rs.getString("name") +
                    ", Marks: " + rs.getDouble("marks")
                );
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE STUDENT
    public static void deleteStudentDB(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student deleted!");
            else
                System.out.println("Student not found!");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // SORT STUDENTS BY MARKS (DESCENDING)
    public static void sortStudentsByMarksDesc() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students ORDER BY marks DESC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Students Sorted by Marks (Descending) ---");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    ", Name: " + rs.getString("name") +
                    ", Marks: " + rs.getDouble("marks")
                );
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}