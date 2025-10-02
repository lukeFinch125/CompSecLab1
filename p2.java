

class p2 {

    public static String cipherTable[][] = {{"E","4","D","1","2","F","B"},{"0","F","7","4","E","2","D"},{"4","1","E","8","D","6","2"},{"F","C","8","2","4","9","1"}};
    public static void main(String[] args) {
        printTable(cipherTable);
        int input = 101101;
        int[] index = getIndex(input);

        String result = cipherTable[index[0]][index[1]];
        System.out.println(result);
    }

    public static void printTable(String[][] table) {
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 7; j++) {
                System.out.printf("%s ", table[i][j]);
            }
            System.out.print("\n");
        }
    }

    public static int[] getIndex(int input) {
        //get row index first
        //get last digit
        int firstDigit = input % 10;
        //get first digit
        int lastDigit = input;
        while(lastDigit >= 10) {
            lastDigit /= 10;
        }
        int rowIndex;
        if(lastDigit == 0 && firstDigit == 0) {
            rowIndex = 0;
        } else if (lastDigit == 0 && firstDigit == 1) {
            rowIndex = 1;
        } else if (lastDigit == 1 && firstDigit == 0) {
            rowIndex = 2;
        } else {
            rowIndex = 3;
        }

        //get column index
        String s = String.valueOf(input);
        String temp = s.substring(1, s.length() -1);

        int middle = Integer.parseInt(temp);

        int power = 1;
        int columnIndex = 0;
        while(middle >= 10) {
            int base = middle % 10;
            columnIndex += Math.pow(base, power);
            middle /= 10;
            power++;
        }

        return new int[] {rowIndex, columnIndex};
    }
}