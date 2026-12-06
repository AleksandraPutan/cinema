package org.academy.controller;

import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class WelcomeController {
    private final Scanner scanner = new Scanner(System.in);
    private static final String STEP_1 = "1";
    private static final String STEP_2 = "2";
    private static final String STEP_0 = "0";

    private static final String WELCOME = """
            Добро пожаловать в Голубая волна
            1. вход
            2. регистрация
            0. выход
            Ввод:
            """;

    private PersonController personController;

    public void start() {
        System.out.println(WELCOME);
        String step = scanner.nextLine();
        if (STEP_1.equals(step)) {
            personController.login();
            //меню входа
        }
        if (STEP_2.equals(step)) {
            personController.create();
            //меню регистрации
        }
        if (STEP_0.equals(step)) {
            //выход из программы
        }

    }


}
