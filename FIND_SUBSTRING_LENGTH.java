// Online Java Compiler
// Use this editor to write, compile and run your Java code online


//Given a string s, find the length of the longest substring without duplicate characters.

//Example 1:

//Input: s = "abcabcbb"
//Output: 3
//Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.




import java.util.*;
class Main {
    public static void main(String[] args) {
        
     String name = "ABCABC";
 Set<Character> uniqueChars = new HashSet<>();
 
int left = 0;
int maxLength = 0;
String maxSubstring = "";

for (int right = 0; right < name.length(); right++) {
    char currentChar = name.charAt(right);
    
    while (uniqueChars.contains(currentChar)) {
        uniqueChars.remove(name.charAt(left));
        left++;
    }

    uniqueChars.add(currentChar);

    if (right - left + 1 > maxLength) {
        maxLength = right - left + 1;
        maxSubstring = name.substring(left, right + 1); // store current window
    }
}

System.out.println("Longest substring: " + maxSubstring);
System.out.println("Length: " + maxLength);

        

    }
}
