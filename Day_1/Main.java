String inputFilePath = "Day_1/input.txt";

void main() throws FileNotFoundException {
    File input = new File(inputFilePath);
    HashMap<Integer, Integer> occurences = new HashMap<>();

    Scanner scanner = new Scanner(input);
    while (scanner.hasNextLine()) {
        occurences.merge(scanner.nextInt(), 1, Integer::sum);
    }

    Integer[] top3 = occurences.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .map(Map.Entry::getKey)
            .limit(3)
            .toArray(Integer[]::new);

    IO.println("Top 3 IDs: " + top3[0] + ", " + top3[1] + ", " + top3[2]);
    IO.println("Multiplication product: " + (top3[0] * top3[1] * top3[2]));

    Integer[] bottom3 = occurences.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .limit(3)
            .toArray(Integer[]::new);

    IO.println("Bottom 3 IDs: " + bottom3[0] + ", " + bottom3[1] + ", " + bottom3[2]);
    IO.println("Multiplication product: " + (bottom3[0] * bottom3[1] * bottom3[2]));
}