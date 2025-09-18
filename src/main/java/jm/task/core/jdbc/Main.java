package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();
        System.out.println("Таблица пользователей создана.");


        userService.saveUser("Семён", "Печкин", (byte) 31);
        System.out.println("User с именем Семён добавлен в базу данных.");
        userService.saveUser("Максим", "Матроскин", (byte) 29);
        System.out.println("User с именем Максим добавлен в базу данных.");
        userService.saveUser("Игорь", "Овечкин", (byte) 40);
        System.out.println("User с именем Игорь добавлен в базу данных.");
        userService.saveUser("Кристина", "Скрипочка", (byte) 25);
        System.out.println("User с именем Кристина добавлена в базу данных.");

        List<User> users = userService.getAllUsers();
        System.out.println("Список пользователей в базе данных:");
        users.forEach(System.out::println);

        userService.cleanUsersTable();
        System.out.println("Таблица пользователей очищена.");

        userService.dropUsersTable();
        System.out.println("Таблица пользователей удалена.");
    }
}