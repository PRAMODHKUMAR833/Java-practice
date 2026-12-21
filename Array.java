/*package mypackage;
public class Array {
    public static void main(String[] args) {
        // single deminsion arrays
        int[] i = new int[5];
        i[0] =   4;
        i[1] = 5;
        i[2] = 6;
        i[3] = 7;
        i[4]  = 8;
        for(int a = 0; a<i.length;a++){
            System.out.println(i[a]);
        }
        int sum = i[0] + i[1] + i[2] + i[3] + i[4];
        System.out.println(sum);
    } 
}
package mypackage;
public  class Array{
    public static void main(String[] args) {
        int[] a = new int[5];
        a[0] = 1;
        a[1] = 2;
        a[2] = 3;
        a[3] = 4;
        a[4] = 5;
        int i =0;
        while (i<a.length) {
            System.out.println(a[i]);
            i++;   
        }
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] num = { 20 , 30 , 40 , 50};
            System.out.println(num[0]);
            System.out.println(num[3]);
            System.out.println(num.length);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] numbers = new int[5];
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
        System.out.println(numbers[4]);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int a[] = {10 , 20 , 30 ,40 , 50};
        for(int i = 0; i<a.length; i++){
            System.out.println(a[i]);
        }
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int a[] = { 10 , 20, 30 ,40 ,50};
        int sum = 0;
        for(int i = 0; i<a.length; i++){
        sum +=a[i];
        }
        System.out.println(sum);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {25,10, 45,30,15};
        int largest = a[0];
        for(int i = 0; i<a.length;i++){
            if(a[i]>largest){
              largest = a[i];
            }
        }
        System.out.println("Largest" + largest);
    }
}
package mypackage;
public  class Array{
    public static void main(String[] args) {
        int[] a = {25, 10 , 45 , 30 , 15};
        int smallest = a[0];
        for(int i =0; i<a.length;i++){
            if(a[i]<smallest){
                smallest = a[i];
            }
        }
        System.out.println("Smallest" + smallest);
    }
}
package mypackage;
public class Array {
    public static void main(String[] args) {
        int[] a ={10, 15,20, 25,30,35};
        int count = 0;
        for(int i =0;i<a.length;i++){
            if(a[i]%2!=0){
                count++;
            }
        }
        System.out.println("Odd Count" +count);
    }   
}
package mypackage;
public class Array {
public static void main(String[] args) {
    int[] a = {5 , -2 , 6, 7,-1 , 4};
    int count = 0;
    for(int i = 0; i<a.length; i++){
        if(a[i]>0){
            count++;
        }
    }
    System.out.println("Postive count" + count);
}
}
package mypackage;
public class Array {
public static void main(String[] args) {
    int[] a = {5 ,-2,6,-7,-1,4};
    int count =0;
    for(int i =0; i<a.length;i++){
        if(a[i]<0){
            count++;
        }
    }
    System.out.println("Negative count" +count);
}
}
package mypackage;
public  class Array{
    public static void main(String[] args) {
        int[] a = {10, -5, 20, -2,30};
        int sum = 0;
        for(int i = 0; i<a.length;i++){
            if(a[i]>0){
                sum+=a[i];
            }
        }
        System.out.println(sum);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {10 , 20 , 30 ,40 ,50};
        int sum = 0;
        for(int i =0; i<a.length;i++){
              sum+=a[i];
        }
        double average = (double) sum/a.length;
       System.out.println(average);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {10 , 25, 45,30,15};
        int largest = 0;
        int secondLargest = -1;
        for(int i = 0;i<a.length;i++){
            if(a[i]>largest){
                secondLargest = largest;
                largest =a[i];
            }
            else if(a[i]>secondLargest && a[i]<largest){
                secondLargest = a[i];
            }
        }
        System.out.println(secondLargest);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {10,25,5,30,15};
        int smallest = 0;
        int secondSmallest = -1;
        for(int i =0; i<a.length;i++){
            if(a[i]<smallest){
                secondSmallest = smallest;
                smallest = a[i];
            }
            else if( a[i]>secondSmallest && a[i]<smallest){
                secondSmallest = a[i];

            }
        }
    }
}
//Reverse Arrays
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {10 ,20 , 30 , 40 , 50};
        for(int i = a.length-1;i>=0;i--){
            System.out.println(a[i]);
        }
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {2 , 5, 1, 9,6};
        int sum = 0;
        for(int i = 0; i<a.length; i++){
            sum+=a[i];
        }
        System.out.println(sum);  
    }
}
package mypackage;
public  class Array{
    public static void main(String[] args) {
        int[] a = {2 , 5 , 3, 9, 6};
        int sum = 0;
        for(int i = 0; i<a.length;i++){
            sum+=a[i];
        }
        double average = (double)(sum)/a.length;
        System.out.println(average);
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        String[] a = {"chai" , "coffee"};
        String[] b = {"milk" , "water" , "coke"};
        String[] result = new String[a.length + b.length];
        for(int i =0; i<a.length;i++){
         result[i] = a[i];
        }
        for(int i = 0;i<b.length;i++){
            result[a.length+1] = b[i];
        }
        for(int i =0;i<result.length;i++){
            System.out.println(result[i]);
        }
    }
}
package mypackage;
public class Array{
    public static void main(String[] args) {
        int[] a = {10 ,45, 20 , 60, 30};
        int maximum =0;
        int maxindex = 0;
        for(int i = 0; i<a.length;i++){
            if(a[i]>maximum){
                maximum = a[i];
            }
        }
        System.out.println(maximum);
        System.out.println(maximum(a[i]));
    }
}*/

