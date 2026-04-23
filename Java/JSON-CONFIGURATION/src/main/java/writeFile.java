public static void writeFile() throws IOException {
    // এই method টা file এ data লিখবে
    // throws IOException → file related error হলে method বাইরে জানাবে

    try {
        // FileWriter object তৈরি করা হচ্ছে
        // "MyFile.txt" → যে file এ লিখবো
        // true → append mode (আগের লেখা মুছবে না, শেষে যোগ হবে)
        FileWriter fw = new FileWriter("MyFile.txt", true);

        // file এ "Hello World" লেখা হচ্ছে
        fw.write("Hello World");

        // নতুন লাইনে যাওয়ার জন্য line break
        // \r\n → Windows OS এর new line
        fw.write("\r\n");

        // আবার নতুন লাইনে "Hello Java!" লেখা হচ্ছে
        fw.write("Hello Java!");

        // খুব গুরুত্বপূর্ণ!
        // file এ লেখা শেষ হলে অবশ্যই close করতে হবে
        // না করলে data save নাও হতে পারে
        fw.close();

    } catch (IOException e) {
        // যদি file write করতে গিয়ে কোনো error হয়
        // যেমন: file permission, disk issue
        e.printStackTrace(); // error details print করবে
    }
}
