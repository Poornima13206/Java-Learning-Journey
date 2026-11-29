//package 2D array;

public class basic {
  public static void main(String[] args) {
    int[][] myarr = new int[2][3];
    myarr[0][0] = 9;
    System.out.println(myarr.length);

    int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
    System.out.println(arr.length);
    System.out.println(arr[0].length);

    //heterogenous array - coloum size may vary 
    int[][] hetarr = {{1,2,3}, {4,5,}, {7,8,9}};
    System.out.println(hetarr.length);
    System.out.println(hetarr[0].length);

    //traversal
    int i = 0;
    while (i < arr.length){
      int j = 0;
      while(j < arr[i].length){
        System.out.println(arr[i][j] + " ");
        j++;
      }
      System.out.println();
      i++;
    }

  }
}
