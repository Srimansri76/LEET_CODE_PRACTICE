// Online Java Compiler
// Use this editor to write, compile and run your Java code online

//You are given two non-empty linked lists representing two non-negative integers.
//The digits are stored in reverse order, and each of their nodes contains a single digit. 
//Add the two numbers and return the sum as a linked list.
//You may assume the two numbers do not contain any leading zero, except the number 0 itself.


//Input: l1 = [2,4,3], l2 = [5,6,4]
//Output: [7,0,8]
//Explanation: 342 + 465 = 807.





class Main {
    public static void main(String[] args) {

        int[] firstset = {2,4,3};
        int[] secondset = {5,6,4};
        
        System.out.println("firstset = {2,4,3};");
        System.out.println("secondset = {5,6,4};");
        
        int num1 = 0;
        int num2 =0;
        
        for(int i = firstset.length-1; i>=0; i--){
            
            num1 = num1*10+firstset[i];
           
        }
         System.out.println("here first set values are array to int with reverese : "+num1); 
       


  for(int i = secondset.length-1; i>=0; i--){
            
            num2 = num2*10+secondset[i];
        }
                    System.out.println("Here second set values are array to int with reverese: "+num2);
                    
                    
                    
                    
                    int result = 0;
                    result = num1+num2;
                    System.out.println("after addition the linked lists: "+ result);
                    
                    int reveresed =0;
                    while(result >0){
                        int digit = result%10;
                        reveresed = reveresed*10+digit;
                        result = result/10;
                    }
                    System.out.println("after reverse the result : " + reveresed );
                    
                  
int resultreversed = 0;

while (reveresed > 0) {
    int digit = reveresed % 10;              // get last digit
    resultreversed = resultreversed * 10 + digit;  // build reverse
    reveresed = reveresed / 10;               // remove last digit
}
System.out.println( resultreversed);  // 807
                    
                    
                    
                    
                    
                    

    }
}
