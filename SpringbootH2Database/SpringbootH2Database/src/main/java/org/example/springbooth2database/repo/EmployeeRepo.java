package org.example.springbooth2database.repo;

import org.example.springbooth2database.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.xml.transform.Result;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
//public class EmployeeRepo {
//    List<Employee> empList= new ArrayList<>();
//    void storeData(){
//
//        empList.add(new Employee(1,"abc",22,60000));
//        empList.add(new Employee(2,"yashu",25,90000));
//        empList.add(new Employee(3,"ram",39,56000));
//
//    }
//
//    public void save(Employee emp){
//        empList.add(emp);
//        System.out.println("data is inserted");
//
//    }
//
//    public List<Employee> findAll() {
//        storeData();
//        return empList;
//
//    }
    public class EmployeeRepo {

    @Autowired
    private JdbcTemplate jdbc;

    public void save(Employee emp) {
        String query = "insert into employee(id,name,age,sal) values(?,?,?,?)";
        int rows = jdbc.update(query, emp.getId(), emp.getName(), emp.getAge(), emp.getSal());
        System.out.println(rows);

    }

    public List<Employee> findAll() {
        String query = "select * from employee";
//            RowMapper<Employee> rowMapper=new RowMapper<Employee>(){
//                @Override
//                public Employee mapRow(ResultSet rs, int columns)throws SQLException {
//                    Employee emp=new Employee();
//                    emp.setId(rs.getInt("id"));
//                    emp.setName(rs.getString("name"));
//                    emp.setAge(rs.getInt("age"));
//                    emp.setSal(rs.getInt("sal"));
//                    return emp;
//
//
//
//
//
//                }
//
//            };
//            List<Employee> list=jdbc.query(query,rowMapper);
//            return list;


        RowMapper<Employee> rowMapper = (rs,  rowNum) ->
        {
            Employee emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setAge(rs.getInt("age"));
            emp.setSal(rs.getInt("sal"));
            return emp;


        };
        List<Employee> list = jdbc.query(query, rowMapper);
        return list;
    }

    public Employee getById(int id) {
        String query = "select *from employee where id=?";
        RowMapper<Employee> rowMapper = ( rs,  rowNum) ->
        {
            Employee emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setAge(rs.getInt("age"));
            emp.setSal(rs.getInt("sal"));
            return emp;


        };
        return jdbc.queryForObject(query, rowMapper, id);


    }


}