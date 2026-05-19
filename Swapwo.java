//swap without third variable 
class Swapwo {

public static void main(String a[])
{
 int n1 = 10;
int n2 = 20;
System.out.print("n1 :");
System.out.println(n1);

System.out.print("n2 :");
System.out.println(n2);
System.out.println("-----------------------");

n1 = n1+n2;
n2 = n1-n2;
n1 = n1-n2;


System.out.print("n1 :");
System.out.println(n1);
System.out.print("n2 :");
System.out.println(n2);
}
}