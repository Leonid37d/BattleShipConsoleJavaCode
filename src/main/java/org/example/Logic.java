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

    public void startSetup(){
        Scanner scanner = new Scanner(System.in);
        String firstPlayer = "";

        while(true){
            System.out.println("Какой игрок добавляет первым?");
            System.out.println("Для выбора игрока 1 введите - 1");
            System.out.println("Для выбора игрока 2 введите - 2");
            System.out.print("Введите значение: ");
            firstPlayer = scanner.nextLine().trim();

            if (firstPlayer.equals("1") || firstPlayer.equals("2")) {
                System.out.println("Выбран игрок - " + firstPlayer);
                break;
            }
            System.out.println("Введено неверное значение!\n");
        }

        if (firstPlayer.equals("1")){
            System.out.println("\n--- Расстановка кораблей Игрока 1 ---");
            setupPlayerShips(scanner, PlayerOneOneShip, PlayerOneTwoShip, PlayerOneThreeShip, PlayerOneFourShip);

            System.out.println("\n--- Расстановка кораблей Игрока 2 ---");
            setupPlayerShips(scanner, PlayerTwoOneShip, PlayerTwoTwoShip, PlayerTwoThreeShip, PlayerTwoFourShip);
        }
        else{
            System.out.println("\n--- Расстановка кораблей Игрока 2 ---");
            setupPlayerShips(scanner, PlayerTwoOneShip, PlayerTwoTwoShip, PlayerTwoThreeShip, PlayerTwoFourShip);

            System.out.println("\n--- Расстановка кораблей Игрока 1 ---");
            setupPlayerShips(scanner, PlayerOneOneShip, PlayerOneTwoShip, PlayerOneThreeShip, PlayerOneFourShip);
        }

        System.out.println("\nОба игрока успешно расставили все корабли! Игра начинается!");
    }

    public void setupPlayerShips(Scanner scanner, List<Pair> oneShip, List<Pair> twoShip,List<Pair> threeShip,List<Pair> fourShip){
        boolean[] isDone = new boolean[5];
        List<Pair> allPlayerShips = new ArrayList<>();

        while(!isDone[1] || !isDone[2] || !isDone[3] || !isDone[4]){
            System.out.println("\nКакой тип кораблей добавите?");
            if (!isDone[1]) System.out.println("1 - Однопалубные (4 шт.)");
            if (!isDone[2]) System.out.println("2 - Двухпалубные (3 шт.)");
            if (!isDone[3]) System.out.println("3 - Трехпалубные (2 шт.)");
            if (!isDone[4]) System.out.println("4 - Четырехпалубные (1 шт.)");

            System.out.println("Введите значение: ");

            int howShip;
            try {
                howShip = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число от 1 до 4!");
                continue;
            }

            if(howShip < 1 || howShip > 4){
                System.out.println("Ошибка: выберите число от 1 до 4!");
                continue;
            }

            if (isDone[howShip]){
                System.out.println("Этот тип кораблей уже расставлен! Выберите другой.");
                continue;
            }

            int shipCount = 5 - howShip;

            for (int i = 1; i <= shipCount; i ++){
                System.out.println("Введите координаты " + howShip + "- палубного корабля №" + i + " (координат: " + howShip + "):");

                List<Pair> targerList = switch (howShip){
                    case 1 -> oneShip;
                    case 2 -> twoShip;
                    case 3 -> threeShip;
                    case 4 -> fourShip;
                    default -> throw new IllegalStateException();
                };

                writeCoordinate(scanner, targerList, allPlayerShips, howShip);
            }

            isDone[howShip] = true;
        }
    }


    public void writeCoordinate(Scanner scanner, List<Pair> targetList, List<Pair> allShips, int expectedSize) {

        boolean isValid = false;

        while (!isValid) {
            String input = scanner.nextLine();
            List<Pair> tempPair = new ArrayList<>();
            boolean hasError = false;

            for (String block : input.split(";")) {
                block = block.trim();
                if (block.isEmpty()) continue;

                String[] cords = block.split(",");
                if (cords.length != 2){
                    System.out.println("Ошибка: неверный формат! Используйте x,y");
                    hasError = true;
                    break;
                }

                int x;
                int y;
                try {
                    x = Integer.parseInt(cords[0].trim());
                    y = Integer.parseInt(cords[1].trim());
                }catch (NumberFormatException e){
                    System.out.println("Ошибка: координаты должны быть числами!");
                    hasError = true;
                    break;
                }


                if (x < 0 || x > 9 || y < 0 || y > 9) {
                    System.out.println("Ошибка: координаты (" + x + ", " + y + ") должны быть от 0 до 9!");
                    hasError = true;
                    break;
                }

                for (Pair p : allShips) {
                    if (Math.abs(p.x - x) <= 1 && Math.abs(p.y - y) <= 1) {
                        System.out.println("Ошибка: координаты (" + x + ", " + y + ") слишком близко к уже существующей точке (" + p.x + ", " + p.y + ")!");
                        hasError = true;
                        break;
                    }
                }
                if (hasError) break;


                for (Pair p : tempPair) {
                    if (p.x == x && p.y == y) {
                        System.out.println("Ошибка: координата (" + x + ", " + y + ") введена дважды!");
                        hasError = true;
                        break;
                    }
                }
                if (hasError) break;

                tempPair.add(new Pair(x, y));
            }

            if (!hasError && tempPair.size() != expectedSize){
                System.out.println("Ошибка: нужно ввести ровно " + expectedSize + " координаты, а вы ввели " + tempPair.size() + "!");
                hasError = true;
            }
            if (!hasError && tempPair.size() > 1) {
                int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
                int minY = Integer.MAX_VALUE, maxY = Integer.MIN_VALUE;

                for (Pair p : tempPair) {
                    if (p.x < minX) minX = p.x;
                    if (p.x > maxX) maxX = p.x;
                    if (p.y < minY) minY = p.y;
                    if (p.y > maxY) maxY = p.y;
                }

                boolean isHorizontal = (minY == maxY) && (maxX - minX == tempPair.size() - 1);
                boolean isVertical = (minX == maxX) && (maxY - minY == tempPair.size() - 1);

                if (!isHorizontal && !isVertical) {
                    System.out.println("Ошибка: координаты должны идти подряд по горизонтали или вертикали без разрывов!");
                    hasError = true;
                }
            }

            if (!hasError && !tempPair.isEmpty()) {
                targetList.addAll(tempPair);
                allShips.addAll(tempPair);
                isValid = true;
            } else {
                System.out.println("Попробуйте ввести координаты заново.\n");
            }
        }
    }

    public void StartGame(){
        startSetup();
        PlayersTurn();
    }


    public void PlayersTurn(){


        WinOrLose();

    }

    public void WinOrLose(){

    }



}
