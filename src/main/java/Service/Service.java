package Service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.EmployeeManagement.Employee;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Service {
	public void saveEmployee() throws IOException, ClassNotFoundException,JsonProcessingException {
		
		//Java obj - serializable - only stores(write only), not read
		Employee wemp = new Employee(101,"hema","Developer");
		
        FileOutputStream fos = new FileOutputStream("resources/employees.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(wemp);

        oos.close();

        System.out.println("Employee saved to employees.ser");
        
        //Deserializable - read only(stored file)
        FileInputStream fis = new FileInputStream("resources/employees.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Employee remp = (Employee) ois.readObject();

        System.out.println(remp.getName());
        
        System.out.println("Return as JSON format");
        
        ObjectMapper mapper=new ObjectMapper();
        String json=mapper.writerWithDefaultPrettyPrinter().writeValueAsString(remp);
        System.out.println(json);
	}
	
	public void fromDBtoJson() throws SQLException, JsonProcessingException {
		// DB Obj to json
				Connection con = DriverManager.getConnection(
		                "jdbc:mysql://localhost:3306/employee",
		                "root",
		                "hema");

		        String sql = "SELECT * FROM employee";

		        Statement stmt = con.createStatement();
		        ResultSet rs = stmt.executeQuery(sql);
		        
		        List<Employee> employees = new ArrayList<>();

		        while(rs.next()) {

		            Employee emp = new Employee();

		            emp.setId(rs.getInt("id"));
		            emp.setName(rs.getString("name"));
		            emp.setRole(rs.getString("role"));

		            employees.add(emp);
		        }
		        
		        ObjectMapper mapper = new ObjectMapper();

		        String json = mapper.writerWithDefaultPrettyPrinter()
		                .writeValueAsString(employees);

		        System.out.println(json);
		        con.close();
	}
	
public void storeEmployee(com.Employee.Employee emp) throws IOException, ClassNotFoundException,JsonProcessingException {
		
		//Java obj - serializable - only stores(write only), not read
		
        FileOutputStream fos = new FileOutputStream("resources/storeemployees.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(emp);

        oos.close();

        System.out.println("Employee saved to storeemployees.ser");
        
        //Deserializable - read only(stored file)
        FileInputStream fis = new FileInputStream("resources/storeemployees.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        com.Employee.Employee remp = (com.Employee.Employee) ois.readObject();

        System.out.println(remp.getName());
        
        System.out.println("Return as JSON format");
        
        ObjectMapper mapper=new ObjectMapper();
        String json=mapper.writerWithDefaultPrettyPrinter().writeValueAsString(remp);
        System.out.println(json);
	}
}
