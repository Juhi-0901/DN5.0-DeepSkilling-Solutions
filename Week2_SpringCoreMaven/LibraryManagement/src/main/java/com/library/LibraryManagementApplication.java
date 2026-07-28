package com.library;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LibraryManagementApplication {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("--- via @Service (annotation-based) ---");
        BookService annotated = ctx.getBean(BookService.class);
        System.out.println(annotated.listBooks());

        System.out.println("--- via XML setter-injected bean ---");
        BookService setterBean = (BookService) ctx.getBean("bookServiceSetter");
        System.out.println(setterBean.listBooks());

        System.out.println("--- via XML constructor-injected bean ---");
        BookService ctorBean = (BookService) ctx.getBean("bookServiceCtor");
        System.out.println(ctorBean.listBooks());

        annotated.addBook(new Book(4L, "Refactoring", "Martin Fowler"));
        System.out.println("After add: " + annotated.listBooks());

        ctx.close();
    }
}
