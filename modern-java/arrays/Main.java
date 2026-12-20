void main() {
    // challenge_1();
    challenge_2();
}

void challenge_1 () {
    final int[] numbers = { 1, 2, 3, 4 };

    // -----------
    // YOUR CODE HERE

    for (int i = 0; i < numbers.length; i++) {
        numbers[i] = 0;
    }

    // -----------
    int total = 0;
    int index = 0;
    while (index < numbers.length) {
        total += numbers[index];
        index += 1;
    }
    IO.println(total);
}

void challenge_2() {
    char[] name = { 'b', 'u', 'l', 'b' };

    // -----------
    // YOUR CODE HERE
    name = new char[] { 'b', 'u', 'l', 'b', 'a', 's', 'a', 'u', 'r' };

    // -----------
    char[] toPrint = name;
    int index = 0;
    while (index < toPrint.length) {
        IO.print(toPrint[index]);
        index++;
    }
    IO.println();
}
