import java.util.Scanner;
public class PROJECT_RESTARENT {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String pname = null;
		int price = 0,total = 0,quantity = 0,ch,a;
		System.out.println("Menu:\n\n");
		System.out.println("1.Coffee\n2.Tea\n3.Ice Cream\n\n");
		System.out.println("Enter Menu(1-3):");
		ch=s.nextInt();
		switch(ch)
		{
		case 1:
			System.out.println("1.Cold Coffee          100 RS");
			System.out.println("2.Coffee With Crush    200 RS");
			System.out.println("3.Hot Coffee           100 RS");
			System.out.println("Enter Menu(1-3):");
			a=s.nextInt();
			System.out.println("Enter Quantity:");
			quantity=s.nextInt();
			if(a==1)
			{
				pname="Cold Coffee";
				price=100*quantity;
				total=100;
			}
			else if(a==2)
			{
				pname="Coffee With Crush";
				price=200*quantity;
				total=200;
			}
			else
			{
				pname="Hot Coffee";
				price=100*quantity;
				total=100;
			}
			break;
			
		case 2:
			System.out.println("1.Tea          50 RS");
			System.out.println("2.Hot Tea     100 RS");
			System.out.println("3.Green Tea   200 RS");
			System.out.println("Enter Menu(1-3):");
			a=s.nextInt();
			System.out.println("Enter Quantity:");
			quantity=s.nextInt();
			if(a==1)
			{
				pname="Tea";
				price=50*quantity;
				total=50;
			}
			else if(a==2)
			{
				pname="Hot Tea";
				price=100*quantity;
				total=100;
			}
			else
			{
				pname="Green Tea";
				price=200*quantity;
				total=200;
			}
			break;
			
		case 3:
			System.out.println("1.Chocalate Ice Cream          200 RS");
			System.out.println("2.ButterScotch Ice Cream       300 RS");
			System.out.println("3.AnjerBadam Ice Cream         400 RS");
			System.out.println("Enter Menu(1-3):");
			a=s.nextInt();
			System.out.println("Enter Quantity:");
			quantity=s.nextInt();
			if(a==1)
			{
				pname="Cocolate Ice Cream";
				price=200*quantity;
				total=200;
			}
			else if(a==2)
			{
				pname="ButterScotch Ice Cream";
				price=300*quantity;
				total=300;
			}
			else
			{
				pname="AnjerBadam Ice Cream";
				price=400*quantity;
				total=400;
			}
			break;
			default:
				System.out.println("Invalid Choice Number");
		}
		System.out.println("-------------------------------------------------------------------------");
		System.out.println("                               Final Bill                                ");
		System.out.println("-------------------------------------------------------------------------");
		System.out.print("Product ID                            Quantity            Price    \n");
	    System.out.println(""+ch+"                                         "+quantity+"\t\t "+total);
	    System.out.println("Product name:"+pname);
		System.out.println("Total Amount:"+price);
		System.out.println("-------------------------------------------------------------------------");
		System.out.println("                               Visit Again                               ");
		System.out.println("-------------------------------------------------------------------------");

	}

}
