import java.util.*;
// public class Array{
    // public static void main(String[] args) {
    //     int marks[] =  new int[100];

    //     Scanner sc = new Scanner(System.in);

    //     marks[0] = sc.nextInt();
    //     marks[1] = sc.nextInt();
    //     marks[2] = sc.nextInt();

    //     System.out.println("phy : " + marks[0]);
    //     System.out.println("Che : " + marks[1]);
    //     System.out.println("Math : " + marks[2]);

    //     int percentage = (marks[0] + marks[1] + marks[2]) / 3;
    //     System.out.println("percentage = " + percentage + "%");
    // }


    // public static void update(int marks[]) {
    //     for(int i=0; i<marks.length; i++){
    //         marks[i] = marks[i]+1;
    //     }
    // }
    // public static void main(String[] args) {
    //     int marks[] = {95, 96, 98};
    //     update(marks);

    //     for(int i=0; i<marks.length; i++){
    //         System.out.println(marks[i]+"");
    //     }
    //     System.out.println();
    // }
// }

//  Linear Search

// public class Array{
//     public static int LinearSearch(int numbers[], int key){
//         for(int i=0; i<numbers.length; i++){
//             if(numbers[i] == key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 8, 10, 12, 14, 16, 18, 20};
//         int key = 12;

//         int index = LinearSearch(numbers, key);
//         if(index == -1){
//             System.out.println("NOT FOUND");
//         }else{
//             System.out.println("key at index : " + index);
//         }
//     }
// }

//  Largest in Array

// public class Array{
//     public static int getLargest(int numbers[]){
//         int largest = Integer.MIN_VALUE;

//         for(int i=0; i<numbers.length; i++){
//             if(largest < numbers[i]){
//                 largest = numbers[i];
//             }
//         }
//         return largest;
//     }
//     public static void main(String[] args) {
//         int numbers[] = {1, 3, 9, 7, 5};

//         System.out.println("Largest value is : " + getLargest(numbers));
//     }
// }

// Binary Search

// public class Array {

//     public static int binarySearch(int numbers[], int key) {
//         int start = 0;
//         int end = numbers.length - 1;

//         while (start <= end) {
//             int mid = (start + end) / 2;

//             if (numbers[mid] == key) {
//                 return mid;
//             }
//             if (numbers[mid] < key) {
//                 start = mid + 1;
//             } else {
//                 end = mid - 1;
//             }
//         }
//         return -1; // key not found
//     }

//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16, 20};
//         int key = 12;

//         System.out.println("Index for key is : " + binarySearch(numbers, key));
//     }
// }

// REVERSE AN ARRAY

// public class Array{
//     public static void reverse(int numbers[]){
//         int first = 0, last = numbers.length-1;

//         while(first < last){
//             int temp = numbers[last];
//             numbers[last] = numbers[first];
//             numbers[first] = temp;

//             first++;
//             last--;
//         }
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10};

//         reverse(numbers);
//         for(int i=0; i<numbers.length; i++){
//             System.out.println(numbers[i]+" ");
//         }
//         System.out.println();
//     }
// }

// PAIRS IN ARRAY

// public class Array{
//     public static void printPairs(int numbers[]){
//         int tp = 0;
//         for(int i=0; i<numbers.length; i++){
//             int curr = numbers[i];
//             for(int j=i+1; j<numbers.length; j++){
//                 System.out.print("(" + curr + "," + numbers[j] + ") ");
//                 tp++;
//             }
//             System.out.println();
//         }
//         System.out.println("Total pairs = " + tp);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10};
//         printPairs(numbers);
//     }
// }

// SUBARRAY

// public class Array{
//     public static void printSubarray(int numbers[]){
//         int ts = 0;
//         for(int i=0; i<numbers.length; i++){
//             int start = i;
//             for(int j=i; j<numbers.length; j++){
//                 int end = j;
//                 for(int k=start; k<=end; k++){
//                     System.out.print(numbers[k]+" ");
//                 }
//                 ts++;
//                 System.out.println();
//             }
//             System.out.println();
//         }
//         System.out.println("total subarrays = " + ts);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10};
//         printSubarray(numbers);
//     }
// }