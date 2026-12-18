void main() {
    challenge_1();
    challenge_2();
    challenge_3();
    challenge_4();
}

void challenge_1() {
    int x = 6;
    if ((x & 1) == 0) {
        IO.println("x is even");
    }
}

void challenge_2() {
    int x = 5;
    if ((x & 1) == 0) {
        IO.println("x is even");
    } else {
        IO.println("x is odd");
    }
}

void challenge_3() {
    // Change this variable to different strings
    // to test your code
    String password = "apple";

    if (password == "abc123") {
        IO.println("allowed");
    } else {
        IO.println(password + " is a wrong password");
    }
}

void challenge_4() {
    String message;

    // Change this variable to different numbers
    // to test your code
    int x = 2;

    message = "The number {%d} is %s".formatted(x, (x & 1) == 0 ? "even" : "odd");

    IO.println(message);
}
