package aaajakotutorial;

public class Qno2 {
    public static void main(String args[]) {
        int number[][] = {{1, 2, 3}, {2, 5, 6}, {4, 4, 6}};
        
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++)
            {
                System.out.print(number[i][j] + " "); 
            }
            System.out.println(); 
        }
    }
}
