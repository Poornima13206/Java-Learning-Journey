//package 10 Array;

public class arrayBasic {
  public static void main(String[] args) {

    //int arr[] = new int[5];
    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 30;
    // arr[3] = 40;
    // arr[4] = 50;

    // System.out.println(arr[0]);
    // System.out.println(arr[1]);
    // System.out.println(arr[2]);
    // System.out.println(arr[3]);
    // System.out.println(arr[4]);
    // System.out.println(arr[5]); // it will give ArrayOutOfBound error

    int[] arr = {10,20,30,40,50};

    int index = 0;
    while (index < arr.length) {
      System.out.println(arr[index]);
      index++;
      
    }

    // array can be any data type even string

    // String[] strArr = new String[4];   //output 4 
    // strArr[0] = "my string";           //even tho we have only one declared the sixe of the arrat is 4 
    // System.out.println(strArr.length);

    // String[] newStrArr = {"first", "second", "third"}; 
    // System.out.println(newStrArr.length);                 // output 3
    
  }
}
