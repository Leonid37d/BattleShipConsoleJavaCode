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

    private List<Pair> PlayerOneHits = new ArrayList<>();
    private List<Pair> PlayerOneMisses = new ArrayList<>();

    private List<Pair> PlayerTwoHits = new ArrayList<>();
    private List<Pair> PlayerTwoMisses = new ArrayList<>();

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
        Scanner scanner = new Scanner(System.in);
        while(true){
            resetAllData();
            ClearConsole();
            startSetup();

            PlayBattle(scanner);

            System.out.println("\n=========================================");
            System.out.println("Хотите сыграть ещё раз?");
            System.out.println("Введите 1 — начать новую игру");
            System.out.println("Введите любой другой символ — выйти");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine().trim();
            if (!choice.equals("1")){
                System.out.println("Выход из игры. Спасибо за игру!");
                break;
            }
        }
    }

//    public void printBothFields(){
//        System.out.println("=== ПОЛЕ ИГРОКА 1 ===");
//        printSingleField(PlayerOneOneShip, PlayerOneTwoShip, PlayerOneThreeShip, PlayerOneFourShip, PlayerOneHits, PlayerOneMisses);
//        System.out.println("=== ПОЛЕ ИГРОКА 2 ===");
//        printSingleField(PlayerTwoOneShip, PlayerTwoTwoShip, PlayerTwoThreeShip, PlayerTwoFourShip, PlayerTwoHits, PlayerTwoMisses);
//    }

    private void printSingleField(List<Pair> oneShip,List<Pair> twoShip,List<Pair> threeShip,List<Pair> fourShip, List<Pair> hitsShip, List<Pair> missShip){
        String[][] field = new String[10][10];

        for (int i = 0; i < 10; i++){
            for (int j = 0; j < 10; j ++){
                field[i][j] = "⬜";
            }
        }

        placeMakers(field, oneShip, "🚢");
        placeMakers(field, twoShip, "🚢");
        placeMakers(field, threeShip, "🚢");
        placeMakers(field, fourShip, "🚢");

        placeMakers(field, missShip, "🟦");
        placeMakers(field, hitsShip, "🟥");

        System.out.println("  ");
        for(int x = 0; x < 10; x++){
            System.out.println(" " + x + " ");
        }
        System.out.println();

        for (int y = 0; y< 10; y++){
            System.out.println(" " + y + " ");
            for (int x = 0; x < 10; x++){
                System.out.println(field[y][x] + " ");
            }
            System.out.println();
        }
    }

    private void placeMakers(String[][] field, List<Pair> coords, String symbol){
        if (coords == null) return;
        for (Pair p : coords){
            if (p.x >= 0 && p.x < 10 && p.y >= 0 && p.y < 10){
                field[p.y][p.x] = symbol;
            }
        }
    }

    public void PlayBattle(Scanner scanner){
        int currentPlayer = 1;
        int playerOneHitDeck = 0;
        int playerTwoHitDeck = 0;
        String lastActionMessage = "Бой начался! Первым стреляет Игрок 1.";

        while(true){
            ClearConsole();
            System.out.println(lastActionMessage);
            System.out.println("-----------------------------------------");

            List<Pair> targetOneShip = (currentPlayer == 1) ? PlayerTwoOneShip: PlayerOneOneShip;
            List<Pair> targetTwoShip = (currentPlayer == 1) ? PlayerTwoTwoShip: PlayerOneTwoShip;
            List<Pair> targetThreeShip = (currentPlayer == 1) ? PlayerTwoThreeShip: PlayerOneThreeShip;
            List<Pair> targetFourShip = (currentPlayer == 1) ? PlayerTwoFourShip: PlayerOneFourShip;

            List<Pair> targetHitsShip = (currentPlayer == 1) ? PlayerTwoHits: PlayerOneHits;
            List<Pair> targetMissShip = (currentPlayer == 1) ? PlayerTwoMisses: PlayerOneMisses;

            int enemyNumber = (currentPlayer == 1) ? 2 : 1;

            System.out.println("Поле Игрока " + enemyNumber + " (цель Игрока " + currentPlayer + "):");
            printRadarField(targetHitsShip, targetMissShip);

            System.out.print("\nХод Игрока " + currentPlayer + ". Введите координаты выстрела (x,y): ");
            String input = scanner.nextLine().trim();

            Pair shot = parseShootCoordinate(input);
            if (shot == null){
                lastActionMessage =  "Ошибка: неверный формат! Введите две цифры от 0 до 9 через запятую (например: 3,4).";
                continue;
            }

            if (containsPair(targetHitsShip, shot.x, shot.y) || containsPair(targetMissShip, shot.x, shot.y)){
                lastActionMessage = "Ошибка: вы уже стреляли в точку (" + shot.x + "," + shot.y + ")! Выберите другую клетку.";
                continue;
            }

            boolean isHit = containsPair(targetOneShip, shot.x, shot.y)
                         || containsPair(targetTwoShip, shot.x, shot.y)
                         || containsPair(targetThreeShip, shot.x, shot.y)
                         || containsPair(targetFourShip, shot.x, shot.y);

            if (isHit){
                targetHitsShip.add(shot);
                if (currentPlayer == 1) playerOneHitDeck++;
                else playerTwoHitDeck++;

                List<Pair> sunkShipDecks = getSunkShipDecks(shot, targetOneShip, targetTwoShip, targetThreeShip, targetFourShip, targetHitsShip);

                if (sunkShipDecks != null){
                    markHaloAroundSunkShip(sunkShipDecks, targetHitsShip, targetMissShip);
                }

                int currentScore = (currentPlayer == 1) ? playerOneHitDeck: playerTwoHitDeck;
                if (currentScore == 20){
                    ClearConsole();
                    System.out.println("ПОПАДАНИЕ! Последний корабль Игрока " + enemyNumber + " уничтожен!");
                    printRadarField(targetHitsShip, targetMissShip);
                    System.out.println("\n=========================================");
                    System.out.println("ПОБЕДА! Игрок " + currentPlayer + " уничтожил все корабли противника!");
                    System.out.println("Игрок " + enemyNumber + " проиграл.");
                    System.out.println("=========================================");
                    break;
                }

                if (sunkShipDecks != null) {
                    lastActionMessage = "УБИТ! Игрок " + currentPlayer + " потопил корабль на (" + shot.x + "," + shot.y + ") и продолжает ход!";
                } else {
                    lastActionMessage = "ПОПАДАНИЕ! Игрок " + currentPlayer + " ранил корабль на (" + shot.x + "," + shot.y + ") и продолжает ход!";
                }
            }
            else {
                targetMissShip.add(shot);
                int nextPlayer = (currentPlayer == 1) ? 2 : 1;
                lastActionMessage = "ПРОМАХ по координатам (" + shot.x + "," + shot.y + ")! Ход переходит к Игроку " + nextPlayer + ".";
                currentPlayer = nextPlayer;
            }
        }
    }

    private List<Pair> getSunkShipDecks(Pair shot, List<Pair> one,List<Pair> two,List<Pair> three,List<Pair> four, List<Pair> hits){
        if (containsPair(one, shot.x, shot.y)){
            return List.of(shot);
        }
        List<Pair> sunk = findDestroyedSegment(shot, two, 2, hits);
        if (sunk != null) return sunk;

        sunk = findDestroyedSegment(shot, three, 3, hits);
        if (sunk != null) return sunk;

        sunk = findDestroyedSegment(shot, four, 4, hits);
        if (sunk != null) return sunk;

        return sunk;
    }

    private List<Pair> findDestroyedSegment(Pair shot, List<Pair> shipList, int deckSize, List<Pair> hits){
        for (int i = 0; i < shipList.size(); i++){
            List<Pair> currentShip = new ArrayList<>();
            boolean shotBelongsToShip = false;
            int hitDecksCount = 0;

            for (int j = 0; j < deckSize; j++){
                Pair deck = shipList.get(i + j);
                currentShip.add(deck);

                if (deck.x == shot.x && deck.y == shot.y){
                    shotBelongsToShip = true;
                }
                if (containsPair(hits, deck.x, deck.y)){
                    hitDecksCount++;
                }
            }

            if (shotBelongsToShip){
                return (hitDecksCount == deckSize) ? currentShip: null;
            }
        }
        return null;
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

    public void resetAllData(){
        PlayerOneOneShip.clear();
        PlayerOneTwoShip.clear();
        PlayerOneThreeShip.clear();
        PlayerOneFourShip.clear();
        PlayerOneHits.clear();
        PlayerOneMisses.clear();

        PlayerTwoOneShip.clear();
        PlayerTwoTwoShip.clear();
        PlayerTwoThreeShip.clear();
        PlayerTwoFourShip.clear();
        PlayerTwoHits.clear();
        PlayerTwoMisses.clear();
    }

    private void markHaloAroundSunkShip(List<Pair> sunkShipDecks, List<Pair> targetHits, List<Pair> targetMisses){
        for (Pair deck: sunkShipDecks){
            for (int dx =-1; dx <= 1; dx++){
                for (int dy = -1; dy <= 1; dy++ ){
                    int nx = deck.x + dx;
                    int ny = deck.y + dy;

                    if (nx >= 0 && nx < 10 && ny >= 0 && ny < 10){
                        targetMisses.removeIf(p -> p.x == nx && p.y == ny);

                        if (!containsPair(targetHits, nx, ny)){
                            targetHits.add(new Pair(nx, ny));
                        }
                    }
                }
            }
        }
    }

    private void printRadarField(List<Pair> hits, List<Pair> misses) {
        String[][] field = new String[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                field[i][j] = "⬜";
            }
        }

        for (Pair p : misses) {
            field[p.y][p.x] = "🟦";
        }
        for (Pair p : hits) {
            field[p.y][p.x] = "🟥";
        }

        System.out.println(" ");
        for (int x = 0; x < 10; x++){
            System.out.println(" " + x + " ");

        }
        System.out.println();

        for (int y = 0; y < 10; y++){
            System.out.println(" " + y + " ");
            for (int x = 0; x < 10; x++){
                System.out.println(field[y][x] + " ");
            }
            System.out.println();
        }
    }

    private Pair parseShootCoordinate(String input){
        String[] parts = input.split(",");
        if(parts.length != 2 ) return null;
        try {
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            if (x < 0 || x > 9 || y < 0 || y > 9) return null;
            return new Pair(x, y);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private boolean checkIfShipSunk(Pair shot, List<Pair> one,List<Pair> two,List<Pair> three,List<Pair> four, List<Pair> hits){
        if (containsPair(one,shot.x,shot.y)) return true;
        if (isSegmentDestroyed(shot, two, 2, hits)) return true;
        if (isSegmentDestroyed(shot, three, 3, hits)) return true;
        if (isSegmentDestroyed(shot, four, 4, hits)) return true;
        return  false;
    }

    private boolean isSegmentDestroyed(Pair shot, List<Pair> shipList, int decSize, List<Pair> hits){
        for (int i = 0; i < shipList.size(); i ++){
            boolean shotBelongsToThisShip = false;
            int hitsDeckCount = 0;
            for(int j = 0; j < decSize; j++){
                Pair deck = shipList.get(i + j);
                if (deck.x == shot.x && deck.y == shot.y){
                    shotBelongsToThisShip = true;
                }
                if(containsPair(hits, deck.x, deck.y)){
                    hitsDeckCount++;
                }

            }

            if (shotBelongsToThisShip){
                return hitsDeckCount == decSize;
            }
        }
        return false;
    }

    private boolean containsPair(List<Pair> list, int x, int y){
        for (Pair p: list){
            if(p.x == x && p.y == y) return true;
        }
        return false;
    }
}
