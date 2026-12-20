void main() {
    // challenge_1();
    // challenge_2();
    // challenge_3();
    // challenge_4();
    // challenge_5();
    // challenge_6();
    // challenge_7("ziad");
    // challenge_8("ziad");
    // challenge_9(15);
    // challenge_10();
    // challenge_11("Damian");
    // challenge_12("Messi");
    challenge_13();
}

void challenge_1() {
    for (int i = 1; i <= 10; i++) IO.println(i);
}

// prints 0..9
void challenge_2() {
    int x = 0;
    while (x < 10) {
        IO.println(x);
        x++;
    }
}

// prints 0..10
void challenge_3() {
    int x = 0;
    while (x <= 10) {
        IO.println(x);
        x++;
    }
}

// prints nothing
void challenge_4() {
    int x = 0;
    while (x < 10) {
        if (x % 3 == 0) {
            break;
        }
        IO.println(x);
        x++;
    }
}

// goes through infinite loop
void challenge_5() {
    int x = 0;
    while (x < 10) {
        if (x % 3 == 0) {
            continue;
        }
        IO.println(x);
        x++;
    }
}

// prints 2..3..4..4..6...
void challenge_6() {
    int x = 1;
    while (x < 10) {
        int y = 2;
        while (y < 5) {
            IO.println(x * y);
            y++;
        }

        x++;
    }
}

void challenge_7(String name) {
    for (char c : name.toCharArray()) {
        IO.println(c);
    }
}

void challenge_8(String name) {
    int len = name.length() - 1;
    for (int i = len; i >= 0; i--) {
        IO.println(name.charAt(i));
    }
}

void challenge_9(int num) {
    IO.println(num);
    while (num > 1) {
        if (num % 2 == 0) {
            num /= 2;
            IO.println(num);
        } else {
            num = num * 3 + 1;
            IO.println(num);
        }
    }
}

void challenge_10() {
    for (int i = 37; i <= 160; i += 3) {
        IO.println(i);
    }
}

void challenge_11(String name) {
    int count = 0;
    for (char c : name.toCharArray()) {
        if ("aAeEiIoOuUyY".indexOf(c) != -1) {
            count++;
        }
    }
    IO.println(count);
}

void challenge_12(String name) {
    int vowelsCount = 0;
    int consonantsCount = 0;
    for (char c : name.toCharArray()) {
        if (Character.isAlphabetic(c) == false) {
            continue;
        } else if ("aAeEiIoOuUyY".indexOf(c) != -1) {
            vowelsCount++;
        } else {
            consonantsCount++;
        }
    }

    if (vowelsCount > consonantsCount) {
        IO.println(name + " is mostly vowels");
    } else if (vowelsCount < consonantsCount) {
        IO.println(name + " is mostly consonants");
    } else {
        IO.println(name + " has an equal number of vowels and consonants");
    }
}

void challenge_13() {
    // Don't think too hard about what these numbers mean.
    int x = 3;
    int y = 0;

    boolean shouldBreak = false;

    outerLoop:
    while (x < 100) {
        while (y < 100) {
            IO.println("x is " + x);
            IO.println("y is " + y);
            x = x * y;
            if (x == 0) {
                break outerLoop;
            }
            y++;
        }
    }

    IO.println("Done");
}
