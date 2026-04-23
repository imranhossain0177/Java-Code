public class WhilePrint {
    public static void main(String[] args) {

        int i = 1; // শুরু 1 থেকে

        while (i <= 10) { // যতক্ষণ i ≤ 10

            System.out.println(i); // i প্রিন্ট করবে
            i++; // i এর মান 1 বাড়াবে (না দিলে infinite loop হবে)
        }
    }
}
