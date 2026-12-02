package org.example;

import java.util.*;


public class Interface extends Logic{

    public void WatchBattleShipArena(){
        String menu;

        while(true){
            ClearConsole();
            System.out.println("Приветствую в игре BattleShipConsole!");
            System.out.println("Начать новую игру - 1");
            System.out.println("Инструкция к игре и механике - 2");
            System.out.println("Выйти из игры - 3");
            menu = System.console().readLine();
            if (Objects.equals(menu, "1") || Objects.equals(menu, "2") || Objects.equals(menu, "3")){
                switch (menu){
                    case "1":
                        StartGame();
                        break;
                    case "2":
                        ClearConsole();
                        SettingGame();
                        System.out.println("Для выхода нажмите на любую клавишу: ");
                        System.console().readLine();
                        break;
                    case "3":
                        ExitGame();
                        break;
                }
            }
            else{
                System.out.println("Введено неверное значение, введите корректное значение 1,2 или 3,");
            }

        }
    }

    public void SettingGame(){
        String[][] battleExample = new String[10][10];
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("----------------------------------------------------Battle___Ship___Rules----------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("Правила игры BattleShip:");
        System.out.println("У каждого игрока есть 4 - однопалубных, 3 - двухпалубных, 2 - трехпалубных и 1 - четырехпалубный корабль");
        System.out.println("Каждый игрок по очереди выставляет свой набор кораблей по координатам:");
        System.out.println("Пример ввода кораблей - Формат заполнения координат:  ");
        System.out.println("x,y - однопалубный корабль");
        System.out.println("x,y;x,y; - двухпалубный корабль");
        System.out.println("x,y;x,y;x,y - двухпалубный корабль");
        System.out.println("x,y;x,y;x,y;x,y - четырехпалубный корабль");
        System.out.println("Примечание: координаты игрока не должны быть далеко расположены друг от друга!");
        System.out.println("Так же корабли не должны быть в плотную друг к другу, между кораблями должна быть хотя-бы 1 клетка или координата разницы!");

        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("----------------------------------------------------Battle___Ship___Example--------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("Пример координат для всех кораблей");
        System.out.println("1,1 - однопалубный корабль");
        System.out.println("3,1;3,2 - двухпалубный корабль размещенный горизонтально");
        System.out.println("5,1;6;1;7,1 - трехпалубный корабль размещенный вертикально");
        System.out.println("9,9;8,9;7,9;6,9 - четырехпалубный корабль размещенный вертикально");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Пример отображения поля перед началом игры");
        for (int i = 0; i < battleExample.length; i++){
            for (int j = 0; j < battleExample[i].length; j++){
                battleExample[i][j] = "⬜";
            }
        }
        OutPlayZone(battleExample);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Пример отображения поля при промахе");

        battleExample[1][1] = "\uD83D\uDFE6";
        OutPlayZone(battleExample);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Пример отображения поля при попадании");
        battleExample[1][1] = "\uD83D\uDFE5";
        OutPlayZone(battleExample);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("Пример отображения поля при уничтожении корабля");

        battleExample[0][0] = "🟥";
        battleExample[0][1] = "🟥";
        battleExample[0][2] = "🟥";
        battleExample[0][3] = "🟥";
        battleExample[1][0] = "🟥";
        battleExample[1][3] = "🟥";
        battleExample[2][0] = "🟥";
        battleExample[2][1] = "🟥";
        battleExample[2][2] = "🟥";
        battleExample[2][3] = "🟥";
        battleExample[1][1] = "🚢";
        battleExample[1][2] = "🚢";
        OutPlayZone(battleExample);
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("------------------------------------------------------Battle___Ship___Game---------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("После заполнения Игроком 1 всех кораблей заполняет свои корабли Игрок 2");
        System.out.println("Игра начинается с хода Игрока 1");

        System.out.println("Процесс игры BattleShip:");
        System.out.println("В консоли выведены два поля и ввод хода игрока который сейчас ходит");
        System.out.println("Игрок 1 вводит координаты своего хода - Формат ввода координат:");
        System.out.println("x,y - Координаты игрока");
        System.out.println("После хода если Игрок 1 не попал по кораблю то ход переходит Игроку 2");
        // Пример хода игрока, что не попал
        for (int i = 0; i < battleExample.length; i++){
            for (int j = 0; j < battleExample[i].length; j++){
                battleExample[i][j] = "⬜";
            }
        }
        battleExample[1][1] = "🟦";
        OutPlayZone(battleExample);
        System.out.println("После перехода хода к Игроку 2 он уже попадает по кораблю и ему дается дополнительный ход до ");
        System.out.println("момента пока он не промахнется. Если игрок уничтожил корабль то ход продолжается до тех пор ");
        System.out.println("пока не промахнется, только в случае промаха ход от Игрока 2 перейдет Игроку 1.");
        System.out.println("Пример поля когда игрок попал по кораблю: ");

        // Пример хода игрока, что попал
        battleExample[1][1] = "🟥";
        OutPlayZone(battleExample);
        System.out.println("Пример поля когда игрок уничтожил корабль: ");
        // Пример хода игрока, что убил корабль
        battleExample[0][0] = "🟥";
        battleExample[0][1] = "🟥";
        battleExample[0][2] = "🟥";
        battleExample[0][3] = "🟥";
        battleExample[1][0] = "🟥";
        battleExample[1][3] = "🟥";
        battleExample[2][0] = "🟥";
        battleExample[2][1] = "🟥";
        battleExample[2][2] = "🟥";
        battleExample[2][3] = "🟥";
        battleExample[1][1] = "🚢";
        battleExample[1][2] = "🚢";
        OutPlayZone(battleExample);
        System.out.println("Игра заканчивается когда один из игроков уничтожит все корабли противника");

    }

    public void OutPlayZone(String[][] battleExample){
        for (int i = 0; i < battleExample.length; i++){
            for (int j = 0; j < battleExample[i].length; j++){
                System.out.print(battleExample[i][j]);
            }
            System.out.println("");
        }
    }

    public void ClearConsole(){
        try{
            String os = System.getProperty("os.name").toLowerCase();
            ProcessBuilder pb = os.contains("win") ? new ProcessBuilder("cmd","/c","cls") : new ProcessBuilder("clear");
            pb.inheritIO().start().waitFor();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void ExitGame(){
        System.exit(0);
    }

}
