/* import java.util.Scanner;
public class Reverseofstring{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr the string");
        String str=sc.nextLine();
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
        System.out.println(rev);
        sc.close();
    }
    
}
 */


import java.util.Scanner;
public class Reverseofstring {

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enetr the string");
        String str=sc.nextLine();
        String words[]=str.split(" ");
        for(int i=0;i<words.length;i++){
            String rev="";
            for(int j=words[i].length()-1;j>=0;j--){
                rev=rev+words[i].charAt(j);
            }
            System.out.print(rev+" ");
        }
        
    }
}