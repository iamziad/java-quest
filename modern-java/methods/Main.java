void main() {
    // printSqaure();
    // printSquareThreeTimes();
    // printSqaure(-3);
    // int x = process("abc");
    // IO.println(x);
    // IO.println(multiply(9, -2));
    int z = subtractInt(add(4, 5), multiply(4, 2));
    IO.println(z);
}

void printSqaure() {
    for (int i = 0; i < 4; i++) {
        IO.println("*".repeat(5));
    }
    IO.println();
}

void printSquareThreeTimes() {
    printSqaure();
    printSqaure();
    printSqaure();
}

void printSqaure(int x) {
    x = Math.abs(x);
    for (int i = 0; i < x; i++) {
        IO.println("*".repeat(5));
    }
    IO.println();
}

int process(String s) {
    return s.length();
}

int multiply(int x, int y) {
    x = Math.abs(x);
    y = Math.abs(y);
    int total = 0;
    for (int i = 0; i < y; i++) {
        total += x;
    }
    return total;
}

// CODE HERE

double add(double x, double y) {
    return x + y;
}

double multiply(double x, double y) {
    return x * y;
}

int subtractInt(double x, double y) {
    return (int) (x - y);
}
