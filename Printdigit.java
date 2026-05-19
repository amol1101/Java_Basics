class Printdigit {

public static void main(String a[])
{

int num =1234;
int unitno = num %10;
int num1 = num/10;
int tenthno = num1%10;
int num2  = num1 / 10;
int hundred = num2%10;
int num3  = num2 / 10;
int thousandno= num3%10;

int sumofdigit = unitno+tenthno+hundred+thousandno; 

System.out.println("num:");
System.out.println(unitno);
System.out.println(tenthno);
System.out.println(hundred);
System.out.println(thousandno);
System.out.println(sumofdigit);

}

}

