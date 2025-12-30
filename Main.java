import java.util.Scanner;

class DigitalAnalyzer{
     int count=0;
    public int countDigit(int num,int d)
    {
       
        int rem=0;
        while(num>0)
            {
                rem=num%10;
                num=num/10;

                if(rem==d)
                {
                    count++;
                }
                
            }
        return count;
    }
}   

class Main {
    public static void main(String[] args){


        DigitalAnalyzer D=new DigitalAnalyzer();
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Number:");
        int n=sc.nextInt();

        System.out.println("Enter D:");
        int dig=sc.nextInt();

        int result= D.countDigit(n,dig);
        System.out.println(result);
    }
}