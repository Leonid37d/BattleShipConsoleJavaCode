package org.example;

import java.util.Objects;

public class Interface {

    public void WatchBattleShipArena(){
        String menu;
        System.out.println("Начать новую игру - 1");
        System.out.println("Инструкция к игре и механике - 2");
        System.out.println("Выйти из игры - 3");
        menu = System.console().readLine();
        if (Objects.equals(menu, "1") || Objects.equals(menu, "2") || Objects.equals(menu, "3")){
            switch (menu){
                case "1":

                    break;
                case "2":

                    break;
                case "3":

                    break;
            }
        }
        else{
            System.out.println("Введено неверное значение, введите корректное значение 1,2 или 3,");
        }

    }

    public void SettingGame(){
        System.out.println("Правила игры BattleShip:");
        System.out.println("У каждого игрока есть 4 - однопалубных, 3 - двухпалубных, 2 - трехпалубных и 1 - четырехпалубный корабль");
        System.out.println("Каждый игрок по очереди выставляет свой набор кораблей по координатам:");
        System.out.println("Пример ввода кораблей - Формат заполнения координат:  ");
        System.out.println("x,y - однопалубный корабль" +
                           "x,y;x,y; - двухпалубный корабль" +
                           "x,y;x,y;x,y - двухпалубный корабль" +
                           "x,y;x,y;x,y;x,y - четырехпалубный корабль");
        System.out.println("Примечание: координаты игрока не должны быть далеко расположены друг от друга!" +
                           "Так же корабли не должны быть в плотную друг к другу, между кораблями должна быть хотя-бы 1 клетка  или координата разницы!");

        System.out.println("Пример координат для всех кораблей");


        System.out.println("После заполнения Игроком 1 всех кораблей заполняет свои корабли Игрок 2");
        System.out.println("Игра начинается с хода Игрока 1");

        System.out.println("Процесс игры BattleShip:");
        System.out.println("В консоли выведены два поля и ввод хода игрока который сейчас ходит");
        System.out.println("Игрок 1 вводит координаты своего хода - Формат ввода координат:");
        System.out.println("x,y - Координаты игрока");
        System.out.println("");






    }

    public void ExitGame(){

    }

}
