import java.util.Scanner;
class prg24
{
public static void main (String[] args) throws java.lang.Exception
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter No: ");
int no=sc.nextInt();
int p=0;
if(no==0)
{
    p=0;
}
else if(no==1)
{
    p=1;
}
else
{
    int first=0;
    int second=1;
    for(int i=2;i<no;i++)
{
    p=2*second+first;
    first=second;
    second=p;
}
}
System.out.print(no+"th pell no is:"+p);
}
}