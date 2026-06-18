import java.util.Scanner;  

 class VariableLengthArray {  
    public static void main(String[] args) {  
        Scanner scanner = new Scanner(System.in);  
        
          
        int[][] run = new int[3][];  

         
        run[0] = new int[6];  
        System.out.println("Enter 6 different values for the first row:");  
        for (int i = 0; i < run[0].length; i++) {  
            run[0][i] = scanner.nextInt();  
        }  

       
        run[1] = new int[7];  
        System.out.println("Enter 7 different values for the second row:");  
        for (int i = 0; i < run[1].length; i++) {  
            run[1][i] = scanner.nextInt();  
        }  

          
        run[2] = new int[9];  
        System.out.println("Enter 9 different values for the third row:");  
        for (int i = 0; i < run[2].length; i++) {  
            run[2][i] = scanner.nextInt();  
        }  

        
        System.out.println("\nVariable Length Array:");  
        for (int i = 0; i < run.length; i++) {  
            for (int j = 0; j < run[i].length; j++) {  
                System.out.print(run[i][j] + " ");  
            }  
            System.out.println();  
        }  

     
    }  
}