

public class ReverseCounting {
    static void printCounting(int num){
        if(num==0){
            return;
        }
        printCounting(num-1);
        System.out.println(num);
       // printCounting(num-1);
    }
    public static void main(String[] args) {
        printCounting(5);
    }
    
}
