package com.luv2code.springboot.cruddemo.dao;

import com.luv2code.springboot.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOImpl implements  EmployeeDAO{
    EntityManager entityManager;
    @Autowired
    EmployeeDAOImpl(EntityManager theEntityManager){
        entityManager=theEntityManager;
    }
    @Override
    public List<Employee> findAll() {
        //create query
        TypedQuery<Employee>theQuery=  entityManager.createQuery("from Employee",Employee.class);

        //execute query and get result list
        List<Employee> employees=theQuery.getResultList();

        //return result list;
        return employees;
    }

    @Override
    public Employee findById(int theid) {
        Employee theEmployee=entityManager.find(Employee.class,theid);
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {
        Employee dbEmployee=entityManager.merge(theEmployee);
        return dbEmployee;
    }

    @Override
    public void deleteById(int theid) {
        Employee delEmployee=entityManager.find(Employee.class,theid);
        entityManager.remove(delEmployee);

    }
}
