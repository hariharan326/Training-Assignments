package com.main;

import com.controller.AuthController;
import com.controller.ProductController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.CategoryProductDto;
import com.enums.Role;
import com.exception.InvalidCredentialsException;

import java.util.List;
import java.util.Scanner;

public class    LMSApp {
    void main(){
        Scanner sc = new Scanner(System.in);
        AuthController authController = new AuthController();
        ProductController productController = new ProductController();
        while(true){
            authController.displayMenu();
            int input = sc.nextInt();
            if(input == 0 )
                break;
            switch(input){
                case 1-> {
                    authController.login();
                }
                case 2-> {
                    authController.signUp();
                    IO.println("SignUp success , please login");
                }
                case 3->{

                    List<CategoryProductDto> list = productController.getCategoryProductStat();
                    if(list.isEmpty()){
                        IO.println("nothing found");
                    }
                    else{
                        list.forEach(System.out::println);
                    }
                }
                default->{}
            }
        }
        sc.close();
    }
}