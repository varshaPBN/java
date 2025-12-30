import java.util.Scanner;
class DigitalAnalyzer{
    public int countDigit(int num,int d)
    {
        int count=0;
        while(num>0)
            {
                num=num%10;
                temp=num;
                num=num/10;

                if(temp==d)
                {
                    count++;
                }
            }
        return count;     

public static void main (String[] args)
{
    
    DigitalAnalyzer d=new DigitalAnalyzer();
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter Number:");
    int n=sc.nextInt();

    System.out.println("Enter D:");
    int dig=sc.nextInt();

    int result= countDigit(n,dig);



    

}