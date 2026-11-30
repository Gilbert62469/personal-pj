import java.util.Scanner;
public class Array2D{
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int[][] A= new int[2][2];
        int[][] B= new int[2][2];
        int[][] C= new int [2][2];
        // taking inputs for A
        System.out.println("Enter values for A");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.println("A["+i+"][" +j +"]");
                A[i][j]= input.nextInt();
            }
        }
        //Taking inputs for B
        System.out.println("Enter values for B");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.println("B["+i+"]["+j+"]");
                B[i][j]=input.nextInt();

            }
        }
        //Adding them together and storing in C
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                C[i][j]= A[i][j] + B[i][j];
            }
        }
        //Displaying the results
        for(int i =0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.println("Your matrices are:");
                System.out.println(C[i][j]);
            }
        }

      input.close();  
    }







    
}
