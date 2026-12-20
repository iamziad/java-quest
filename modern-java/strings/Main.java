void main() {
    palindrome("Dot saw I was Tod");
    convertStrToArr("ziad ahmed");

    // not including end
    String is = "this is string".substring(5, 7); // substring works with String
    String is2 = (String) "this is string".subSequence(5, 7); // subSequence works with charSequence

    String path = "/home/user/index.html";
    Filename myHomePage = new Filename(path, '/', '.');
    IO.println("Extension = " + myHomePage.extension());
    IO.println("Filename = " + myHomePage.filename());
    IO.println("Path = " + myHomePage.path());
}

void palindrome(String str) {
    int len = str.length();
    char[] charArr = new char[len];
    for (int i = 0; i < len; i++) {
        charArr[i] = str.charAt(len - 1 - i);
    }
    String reversed = new String(charArr);
    IO.println(reversed);
}

void convertStrToArr(String str) {
    int len = str.length();
    char[] buf = new char[len];

    // getChars() copies string from src to dest into an array.
    str.getChars(0, len, buf, 0);

    for (int i = 0; i < buf.length; i++) {
        IO.print(buf[i]);
    }
    IO.println();
}
