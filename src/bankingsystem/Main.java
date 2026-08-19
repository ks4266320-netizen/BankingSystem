package bankingsystem;
import java.util.Scanner;
public class Main {
public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	while(true) {
	System.out.println("1.account");
	System.out.println("2.deposit");
	System.out.println("3.view accounts");
	System.out.println("4.registration");
	System.out.println("5.withdrawl money");
	System.out.println("6.transaction");
	System.out.println("7.delete account");
	System.out.println("8.view users");
	System.out.println("9.view transactions");
	System.out.println("10.login");
	System.out.println("11.delete users");
	System.out.println("12.exit");
	System.out.println("enter choice:");
	int choice=sc.nextInt();
	switch(choice) {
	case 1:
		System.out.println("enter user id:");
		int user_id=sc.nextInt();
		account.createAccount(user_id);
		break;
	case 2:
		System.out.print("enter accountId:");
		int accountId=sc.nextInt();
		System.out.print("enter amount:");
		double amount=sc.nextInt();
		System.out.print("enter description:");
		String des=sc.nextLine();
		deposit.depositMoney(accountId,amount,des);
		break;
	case 3:
		viewaccounts.viewaccounts();
		break;
	case 4:
		sc.nextLine();
		System.out.println("enter a username:");
		String username=sc.nextLine();
		System.out.println("enter password:");
		String password=sc.nextLine();
		register.registeruser(username,password);
		break;
	case 5:
		System.out.println("enter account id");
		int account_id=sc.nextInt();
		System.out.println("enter amount:");
		int amount1=sc.nextInt();
		sc.nextLine();
		System.out.println("enter description:");
		String description=sc.nextLine();
		withdraw.withdrawMoney(account_id,amount1,description);
		break;
		default:
			System.out.println("invalid choice");
			break;
		case 6:
			System.out.println("enter accountId to send:");
			int senderAccountId=sc.nextInt();
			sc.nextLine();
			System.out.println("enter receiver account number:");
			String receiverAccountNumber=sc.nextLine();
			System.out.println("enter amount:");
			double amount2=sc.nextDouble();
			sc.nextLine();
			System.out.println("enter description:");
			String description1=sc.nextLine();
		transfer.transferMoney(senderAccountId,receiverAccountNumber,amount2,description1);
		break;
		case 7:
			System.out.println("enter account id:");
			int accountid=sc.nextInt();
			delete_account.deleteAccount(accountid);
			break;
		case 8:
			view_users.viewUsers();
			break;
		case 9:
			view_transactions.viewTransactions();
			break;
		case 10:
			sc.nextLine();
			System.out.println("enter username");
			String username1=sc.nextLine();
			System.out.println("enter password");
			String password1=sc.nextLine();
			login.loginUser(username1, password1);
			break;
		case 11:
			System.out.println("enter user id:");
			int user_id1=sc.nextInt();
			delete_user.deleteUser(user_id1);
			break;
			case 12:
			System.out.println("exit successfull");
			return;
	}
	}
}
}
