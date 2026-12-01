package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int menu = 0;
        System.out.println("Приветствую в игре BattleShipConsole!");


        while(true){
            System.out.println("Начать новую игру - 1");
            System.out.println("Инструкция к игре и механике - 2");
            System.out.println("Выйти из игры - 3");
            menu = Integer.parseInt(System.console().readLine());

            switch (menu){
                case 1:

                    break;
                case 2:

                    break;
                case 3:

                    break;
            }
        }


    }
}