package com.library;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.library.service.BookService;

public class LibraryManagementApplication {
    public static void main(String[] args) {
        // Spring reads applicationContext.xml and builds all beans defined in it
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Fetch the setter-injected bean
        BookService setterService = (BookService) context.getBean("bookServiceSetter");
        System.out.println("[Setter Injection] " + setterService.getBookDetails(101));

        // Fetch the constructor-injected bean
        BookService constructorService = (BookService) context.getBean("bookServiceConstructor");
        System.out.println("[Constructor Injection] " + constructorService.getBookDetails(102));
    }
}