void main() {
    // challenge_1();
    // challenge_2();
    // challenge_3();
    // challenge_4();
    // challenge_5();
    // challenge_6(4, 3);
    challenge_7(6);
}

void challenge_1() {
    int i = 0;
    while (i <= 15) {
        IO.println(i++);
    }
}

void challenge_2() {
    int i = 15;
    while (i >= 0) {
        IO.println(i--);
    }
}

void challenge_3() {
    int i = 14;
    while (i > 0) {
        IO.println(i--);
    }
}

void challenge_4() {
    for (int i = 53; i < 66; i += 3) {
        IO.println(i);
    }
}

//     *****
//     *****
//     *****
//     *****
void challenge_5() {
    for (int i = 0; i < 4; i++) {
        IO.println("*****");
    }
}

void challenge_6(int x, int y) {
    for (int i = 0; i < y; i++) {
        IO.println("*".repeat(x));
    }
}

//    **
//   ****
//  ******
// ********
//  ******
//   ****
//    **

void challenge_7(int x) {
    // upper half
    int spaces = x;
    for (int i = 1; i <= x; i++) {
        IO.print(" ".repeat(spaces--));
        IO.println("*".repeat(i * 2));
    }

    // lower half
    int mid = x * 2;
    spaces = 1;
    for (int i = 0; i < x - 1; i++) {
        IO.print(" ".repeat(++spaces));
        mid-=2;
        IO.println("*".repeat(mid));
    }
}
