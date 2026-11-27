//package 10 Array;

import java.util.Scanner;

public class arraySearching {
  public static void main(String[] args) {
    
    int[] arr = {20, 30, 34, 25, 57, 67, 23, 89, 46, 14, 77};
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the number u want to search");
    int num = input.nextInt();
    boolean isfound =isfound(arr , num);
    if(isfound){
      System.out.println("Your number is found in the array");
    }
    else{System.out.println("Your number is not found in the array");
    }
    input.close();
  }

  public static boolean isfound(int[] arr, int num){
    int index =0;
    while (index < arr.length){
      if(arr[index] == num){
        return true;
      }
    }
    return false;
  }
}
