package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.exception.InvalidInputException;
import com.model.Address;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;

import java.util.List;
import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    AdminDao adminDao = new AdminDaoImpl();

    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor");
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5 to view course info for specific department");
        IO.println("6 to view course info with sorting options");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public void instructorSignUp() {
        IO.println("Enter name: ");
        String name = sc.nextLine();
        IO.println("Enter username: ");
        String username = sc.nextLine();
        IO.println("Enter password: ");
        String password = sc.nextLine();
        IO.println("Enter primary contact: ");
        String phone = sc.nextLine();
        IO.println("Enter main email: ");
        String email = sc.nextLine();
        IO.println("Enter salary: ");
        String salaryInput = sc.nextLine();
        IO.println("Enter city: ");
        String city = sc.nextLine();
        IO.println("Enter pincode: ");
        String pincode = sc.nextLine();

        try {
            double salary;
            try {
                salary = Double.parseDouble(salaryInput.trim());
            } catch (NumberFormatException e) {
                throw new InvalidInputException("Salary must be a number");
            }

            User user = new User(username.trim(), password.trim(), Role.INSTRUCTOR, true);
            Contact contact = new Contact();
            contact.setPrimaryContact(phone.trim());
            contact.setPrimaryEmail(email.trim());
            Address address = new Address();
            address.setCity(city.trim());
            address.setPincode(pincode.trim());

            Instructor instructor = new Instructor();
            instructor.setName(name.trim());
            instructor.setSalary(salary);
            instructor.setUser(user);
            instructor.setContact(contact);
            instructor.setAddress(address);

            adminDao.onboardInstructor(instructor);
            IO.println("Instructor onboarded successfully");
        } catch (InvalidInputException e) {
            IO.println(e.getMessage());
        }
    }

    public List<InstructorDto> getInstructorInfo() {
        return adminDao.getInstructorInfo();
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }

    public List<LearnerDto> getLearnerInfo() {
        return adminDao.getLearnerInfo();
    }

    public List<CourseDto> getCourseInfoByDepartment() {
        return adminDao.getCourseInfoByDepartment();
    }

    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }
}