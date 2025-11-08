
//Given two sorted arrays nums1 and nums2 Find the Median

//Example 1:

//Input: nums1 = [1,3], nums2 = [2]
//Output: 2.00000
//Explanation: merged array = [1,2,3] and median is 2.










import java.util.*;
class Main {
    public static void main(String[] args) {

int[] num1 = {1,3};
int[] num2 = {2};

int[] mergedarray = new int [num1.length + num2.length];

for (int i=0; i<num1.length; i++){
    mergedarray[i] = num1[i];
    
}

for (int j =0; j<num2.length; j++){
    
    mergedarray[num1.length +j] = num2[j];
}


System.out.println("Merged array values : " + Arrays.toString(mergedarray));

Arrays.sort(mergedarray);

System.out.println("Merged arrays after sort  values : " + Arrays.toString( mergedarray));

int n = mergedarray.length;


try{

if(n%2==0){
    
    Double median = (mergedarray[n/2-1]+mergedarray[n/2]) /2.0;
    System.out.println ( " Here is  the length of array is : " + n);
    System.out.println("Finally its EVEN and Median is : " + median);
} else {
    int median = mergedarray[n/2];
    System.out.println ( " Here is  the length of array is : " + n);
    System.out.println("Finally its Odd and Median is : " + median);
    
}
}catch (Exception e ){
    
    System.out.println("Error while finding median: " + e.getMessage());
}
}

}
