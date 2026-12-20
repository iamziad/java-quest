void main() {
    // challenge_1(10, 10);
    // challenge_2();

    var winnerA =
            winner(
                    new String[][] {
                        new String[] {"X", "X", ""},
                        new String[] {"O", "", ""},
                        new String[] {"O", "", ""}
                    });

    IO.println(winnerA);

    var winnerB =
            winner(
                    new String[][] {
                        new String[] {"X", "X", "X"},
                        new String[] {"O", "O", "X"},
                        new String[] {"O", "", "O"}
                    });

    IO.println(winnerB);

    var winnerC =
            winner(
                    new String[][] {
                        new String[] {"O", "X", "O"},
                        new String[] {"O", "O", "X"},
                        new String[] {"O", "X", "O"}
                    });

    IO.println(winnerC);
}

void challenge_1(int r, int c) {
    int[][] xs = new int[r][c];

    for (int i = 0; i < xs.length; i++) {
        for (int j = 0; j < xs[0].length; j++) {
            xs[i][j] = j;
        }
    }

    for (int i = 0; i < xs.length; i++) {
        for (int j = 0; j < xs[0].length; j++) {
            IO.print(xs[i][j] + " ");
        }
        IO.println();
    }
}

void challenge_2() {
    char[][] picture =
            new char[][] {
                new char[] {' ', ' ', ' ', ' '},
                new char[] {' ', '*', '*', ' '},
                new char[] {'\\', ' ', ' ', '/'},
                new char[] {' ', '-', '-', ' '}
            };

    for (char[] row : picture) {
        for (char col : row) {
            IO.print(col);
        }
        IO.println();
    }
}

void challenge_3() {
    final char[][] picture = new char[5][5];
}

//     new String[] { "X", "X", "X" },
//     new String[] { "O", "O", "X" },
//     new String[] { "O", "", "O" }

String winner(String[][] ticTacToe) {
    int len = ticTacToe.length;

    // check for rows and columns
    for (int i = 0; i < len; i++) {
        String rowWinner = ticTacToe[i][0];
        String colWinner = ticTacToe[0][i];

        // check row winner
        for (int j = 1; j < len; j++) {
            if (!rowWinner.equals(ticTacToe[i][j])) {
                rowWinner = null;
                break;
            }
        }

        if (rowWinner != null && !rowWinner.isEmpty()) return colWinner;

        // check col winner
        for (int j = 1; j < len; j++) {
            if (!colWinner.equals(ticTacToe[j][i])) {
                colWinner = null;
                break;
            }
        }

        if (colWinner != null && !colWinner.isEmpty()) return colWinner;
    }

    return null;
}
