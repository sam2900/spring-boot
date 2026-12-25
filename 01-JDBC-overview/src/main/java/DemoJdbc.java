import java.sql.*;

public class DemoJdbc {
    public static void main() throws ClassNotFoundException, SQLException {

        //Load & Register the driver -- optional
        //if we comment the below, the code will work
        Class.forName("org.postgresql.Driver");

        //create connection
        //Connect the application with your DB -> this we do by creating a connection object
        //below Connection is just an interface so we have to use DriverManager to get connection and provide details
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/demo","","");
        System.out.println("Connection Established");

        //Create statement - this is an interface and connection object will get the implementation
        Statement st = con.createStatement();

//        //Execute statement - statement object has different methods
//        //now this will return a ResultSet, which again is an interface and we will get the instance of resultSet
//        ResultSet rs = st.executeQuery("Select sname from student where sid=2");
//
//        //move the cursor to the next line - first record
//        rs.next();
//
//        //find the name using getString() and give the column name or index
//        String name=rs.getString("sname");
//
//        System.out.println("Name of the student is: " + name);

//        //Fetching all records
//        ResultSet rs = st.executeQuery("select * from student");
//        //now we are not sure about the length of the result - use rs.next()
//        while(rs.next()){
//            System.out.println(
//                    rs.getInt(1) + " - "
//                    + rs.getString(2) + " - "
//                    + rs.getInt(3)
//            );
//        }

        //CRUD Operations
        //sql query changes and the method we use here is execute()
        //update for update and delete is, we need to change the below query
        //it returns false, the statement
//        st.execute("insert into student values (6,'Ada',100)");

        //prepared statements
        PreparedStatement pst = con.prepareStatement("insert into student values (?,?,?)");
        //basically when we have value, which are dependent on user input or input from other places, we can use
        //prepared statement

        //this is how we inject the variables or ? values
        pst.setInt(1,7);
        pst.setString(2,"Max");
        pst.setInt(3,50);

        pst.execute();

        con.close();
        System.out.println("Connection closed");

    }
}

/*
    7 Steps for JDBC operation
    1: Import the package
    2: Load & Register the driver
    3: Create Connection
    4: Create Statement
    5: Execute Statement
    6: Process Results
    7: Close Connection
 */
