package org.academy.controller;

import org.academy.entity.Person;
import org.academy.service.PersonService;

import java.util.Scanner;


public class PersonController {
    private final Scanner scanner = new Scanner(System.in);

    private static final String REGISTRATION = """
             Меню регистрации.
            """;

    private static final String LOGIN = """
             Вход в аккаунт.
            """;


    private final PersonService personService;

    public void login(){
        System.out.println(LOGIN);
        System.out.println("Введите логин:");
        String username = scanner.nextLine();
        System.out.println("Введите пароль:");
        String password = scanner.nextLine();
        Person person = new Person(username, password);
        //validatePerson();
        personService.check(person);
    }

    public void create() {
        System.out.println(REGISTRATION);
        System.out.println("Введите логин:");
        String username = scanner.nextLine();
        System.out.println("Введите пароль:");
        String password = scanner.nextLine();
        System.out.println("Введите почту:");
        String email = scanner.nextLine();
        Person person = new Person(username, password, email);
        //validatePerson();
        personService.create(person);
    }

    public PersonController(PersonService personService) {
        this.personService = personService;
    }
}
