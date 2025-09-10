public class HarshadNumber {
	public static void main(String[]args) {
		int n=18;
		int temp=n;
		int sum=0;
		while(n>0) {
		int  digit=n%10;
		sum=sum+digit;
		n=n/10;
	}
	if(temp%sum==0) {
		System.out.println("harshad number");
		}else {
			System.out.println("not harshad number");
		}

}
}