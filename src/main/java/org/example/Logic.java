package org.example;
import java.util.*;

public class Logic {

    public static class Pair{
        public int x;
        public int y;

        public Pair(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    private List<Pair> PlayerOneOneShip = new ArrayList<>();
    private List<Pair> PlayerOneTwoShip = new ArrayList<>();
    private List<Pair> PlayerOneThreeShip = new ArrayList<>();
    private List<Pair> PlayerOneFourShip = new ArrayList<>();

    private List<Pair> PlayerTwoOneShip = new ArrayList<>();
    private List<Pair> PlayerTwoTwoShip = new ArrayList<>();
    private List<Pair> PlayerTwoThreeShip = new ArrayList<>();
    private List<Pair> PlayerTwoFourShip = new ArrayList<>();


    public void addOneShip(){

        System.out.println("Какой игрок добавляет первым? ");
        System.out.println("Для выбора игрока 1 введите - 1 ");
        System.out.println("Для выбора игрока 2 введите - 2 ");
        System.out.print("Введите значение: ");
        String player = System.console().readLine();
        if (Objects.equals(player, "1") || Objects.equals(player, "2")){
            System.out.println("Выбран игрок - " + player);
        }
        else{
            System.out.println("Введено неверное значение");
            while (true) {
                System.out.print("Введите значение: ");
                player = System.console().readLine();

                if (Objects.equals(player, "1") || Objects.equals(player, "2")){
                    System.out.println("Выбран игрок - " + player);
                    break;
                } else {
                    System.out.println("Введено неверное значение");
                }

            }
        }

        System.out.println("Какой корабль добавите? ");
        System.out.println("Для добавления однопалубного корабля введите - 1");
        System.out.println("Для добавления двухпалубного корабля введите - 2");
        System.out.println("Для добавления трехпалубного корабля введите - 3");
        System.out.println("Для добавления четырехпалубного корабля введите - 4");
        int howShip = Integer.parseInt(System.console().readLine("Введите ваше значение: "));
        // if проверка корабля на то поставлен ли он или нет
        // проверка на то все ли корабли поставлены
        // возможность изменить координаты ?
        int colShip = 0;
        if (howShip == 1){
            colShip = 4;
        } else if (howShip == 2) {
            colShip = 4;
        } else if (howShip == 3) {
            colShip = 4;
        }else if (howShip == 4){
            colShip = 4;
        }

        for (int i = 0; i < colShip; i++){
            switch (player){
                case "1":
                    switch (howShip){
                        case 1:
                            System.out.println("Введите координаты однопалубного корабля (формат: x,y): ");
                            writeCoordinate(PlayerOneOneShip);
                            break;
                        case 2:
                            System.out.println("Введите координаты двухпалубного корабля (формат: x,y;x,y): ");
                            writeCoordinate(PlayerOneTwoShip);
                            break;
                        case 3:
                            System.out.println("Введите координаты трехпалубного корабля (формат: x,y;x,y;x,y): ");
                            writeCoordinate(PlayerOneThreeShip);
                            break;
                        case 4:
                            System.out.println("Введите координаты четырехпалубного корабля (формат: x,y;x,y;x,y;x,y): ");
                            writeCoordinate(PlayerOneFourShip);
                            break;
                    }
                    break;
                case "2":
                    switch (howShip){
                        case 1:
                            System.out.println("Введите координаты однопалубного корабля (формат: x,y): ");
                            writeCoordinate(PlayerTwoOneShip);
                            break;
                        case 2:
                            System.out.println("Введите координаты двухпалубного корабля (формат: x,y;x,y): ");
                            writeCoordinate(PlayerTwoTwoShip);
                            break;
                        case 3:
                            System.out.println("Введите координаты трехпалубного корабля (формат: x,y;x,y;x,y): ");
                            writeCoordinate(PlayerTwoThreeShip);
                            break;
                        case 4:
                            System.out.println("Введите координаты четырехпалубного корабля (формат: x,y;x,y;x,y;x,y): ");
                            writeCoordinate(PlayerTwoFourShip);
                            break;
                    }
                    break;
            }
        }
    }

    public void writeCoordinate(List<Pair> targetList){
        Scanner scanner = new Scanner(System.in);
        boolean isValid = false;
        while(!isValid){
            String input = scanner.nextLine();
            List<Pair> tempPair = new ArrayList<>();
            boolean hasError = false;

            for (String block: input.split(";")){
                block = block.trim();

                if (block.isEmpty()) continue;
                String[] cords = block.split(",");
                int x = Integer.parseInt(cords[0].trim());
                int y = Integer.parseInt(cords[1].trim());

                if (x < 0 || x > 9 || y < 0 || y > 9){
                    System.out.println("Ошибка: координаты (" + x + ", " + y + ") должны быть от 0 до 9!");
                    hasError = true;
                    break;
                }
                for (Pair p: targetList){
                    if (Math.abs(p.x - x) <= 1 && Math.abs(p.y - y) <= 1) {
                        System.out.println("Ошибка: координаты (" + x + ", " + y + ") слишком близко к уже существующей точке (" + p.x + ", " + p.y + ")!");
                        hasError = true;
                        break;
                    }
                }
                if (hasError) break;

                for (Pair p : targetList){
                    if(Math.abs(p.x - x) <= 1 && Math.abs(p.y - y) <= 1){
                        System.out.println("Ошибка: введённые координаты (" + x + ", " + y + ") и (" + p.x + ", " + p.y + ") находятся слишком близко друг к другу!");
                        hasError = true;
                        break;
                    }
                }
                if (hasError) break;;

                targetList.add(new Pair(x, y));
                break;
            }
            if (!hasError && !targetList.isEmpty()) {
                targetList.addAll(targetList);
                isValid = true; // Завершаем цикл while
            } else {
                System.out.println("Попробуйте ввести координаты заново.\n");
            }
        }
    }

    public void PlayersTurn(){


    }

    public void WinOrLose(){

    }



}
