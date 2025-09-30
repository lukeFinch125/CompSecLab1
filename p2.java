class p2 {

    public static String cipherTable[][] = {{"E","4","D","1","2","F","B"},{"0","F","7","4","E","2","D"},{"4","1","E","8","D","6","2"},{"F","C","8","2","4","9","1"}};
    public static void main(String[] args) {
        printTable(cipherTable);
    }

    public static void printTable(String[][] table) {
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 7; j++) {
                System.out.printf("%s ", table[i][j]);
            }
            System.out.print("\n");
        }
    }
}