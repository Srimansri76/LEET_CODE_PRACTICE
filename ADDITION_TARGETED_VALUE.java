// Online Java Compiler
// Use this editor to write, compile and run your Java code online

//Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

//You may assume that each input would have exactly one solution, and you may not use the same element twice.

//You can return the answer in any order.

 

//Example 1:

//Input: nums = [2,7,11,15], target = 9
//Output: [0,1]
//Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].





class Main {
    public static void main(String[] args) {

        int[] numbers = {2,7,11,15,2,8,10,6,5};

        int y = 26;
        int result;
        boolean found = false;

         for(int i=0; i<numbers.length; i++){

            for (int j=i+1; j<numbers.length; j++){
                
                result = numbers[i] + numbers[j];

                if(result== y){
                    System.out.println("Success! Found at indexes: " + i + " and " + j);
                    System.out.println("Values are: " + numbers[i] + " + " + numbers[j] + " = " + y);
                    
                    found = true;
                    break;
                }
                
                if(found){break;}
                
                    
                }
                if(!found){
                    System.out.println("!!!!!!!! Not Found the Target Value !!!!!!!");
            }
         }

    }
}
