class recursioneg1 {
    static int count=0;
   static int a=10;
    static void q(){
        count ++;
        if (count<=9) {
            System.out.println("The sum of nine numbers equal to" + (a + (a - 1)));
            q();
        }
    }
    public static void main (String[] args){
        q();
    }
}
