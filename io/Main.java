void main() {
    // basic_io();
    // challenge_1();
    // challange_2();
    // challange_3();
    challange_4();
}

void basic_io() {
    String name = IO.readln("What's your name? ");
    IO.println("Hello " + name);
    int yearOfBirth = Integer.parseInt(IO.readln("What's your year of birth? "));
    int age = java.time.Year.now().getValue() - yearOfBirth;
    IO.println("You are " + age + " years old");
}

void challenge_1() {
    String name = IO.readln("What's your name? ");
    IO.println("Hello %s!".formatted(name));
}

void challange_2() {
    int age = Integer.parseInt(IO.readln("What's your age? "));
    int yearOfBirth = java.time.Year.now().getValue() - age;
    IO.println("You born in " + yearOfBirth);
    IO.println("Next year you will be %d old!".formatted(age + 1));
}

void challange_3() {
    double firstDouble = Double.parseDouble(IO.readln("Enter the first number: "));
    double secondDouble = Double.parseDouble(IO.readln("Enter the second number: "));
    IO.println("%.2f + %.2f = %.2f".formatted(firstDouble, secondDouble, firstDouble + secondDouble));
}

void challange_4() {
    String phrase = """
        I saw a <noun> today and <past tense verb>.
        Unfortunately the <noun> stopped me at the <noun>.
        """;
    IO.println(phrase);
    IO.println();

    String[] answers = IO.readln("Fill the placeholders: ").split(" ");

    String result = """
        I saw a %s today and %s.
        Unfortunately the %s stopped me at the %s.
        """.formatted((Object[]) answers);

    IO.println("Your answers are: " + java.util.Arrays.toString(answers));
    IO.println("The result is: ");
    IO.println(result);
}
