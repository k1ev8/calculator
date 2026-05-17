package org.example;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner Scanner = new Scanner(System.in);
        Boolean calculator = true;

            System.out.println("1 - Вход");
            System.out.println("2 - Регистрация");
            System.out.println("3 - Выход");
            int numberOfList = Scanner.nextInt();
            Scanner.nextLine();

            while (calculator) {
            switch (numberOfList) {
                case 1:
                    System.out.print("Введите логин: ");
                    String login = Scanner.nextLine();

                    System.out.print("Введите пароль: ");
                    int password = Integer.parseInt(Scanner.nextLine());
                    User.login(login, password);z

                   if (User.YesOrNo == 1) {
                       System.out.println("lol");
                   }else {
                       System.out.println("lox");
                   }
                    break;
                case 2:
                    System.out.print("Введите логин: ");
                    String NewLogin = Scanner.nextLine();

                    System.out.print("Введите пароль: ");
                    int NewPassword = Integer.parseInt(Scanner.nextLine());

                    User.addUser(NewLogin, NewPassword);
                    break;
                case 3:
                    System.out.println("Удачи!");
                    calculator = false;
                    break;

                default:
                    System.out.println("Неверно попробуй еще раз");
                    System.out.println("1 - Вход");
                    System.out.println("2 - Регистрация");
                    System.out.println("3 - Выход");
                    numberOfList = Scanner.nextInt();
                    Scanner.nextLine();
            }
        }
    }
}
