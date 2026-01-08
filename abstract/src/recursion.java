public class recursion {
    static int count = 0;

    static void p() {
        count++;
        if (count <= 10) {
            System.out.println("Hello World");
            p();
        }}
        public static void main (String[]args){
            p();
        }
    }
