import java.util.Scanner;
class fibonacci{
public static int fib(int x){
if(x==1) return 1;
else if(x==0) return 0;
return fib(x-1)+fib(x-2);
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int x=sc.nextInt();
System.out.println(fib(x));
}
}