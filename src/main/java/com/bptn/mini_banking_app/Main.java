package com.bptn.mini_banking_app;

import java.util.Scanner;

import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.ui.CustomerMenuUI;
import com.bptn.mini_banking_app.util.ScreenUtil;

public class Main {

  public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);
      AccountModel accountModel = new AccountModel("6107484909", "Kingsley");
      BankService bank = new BankService(accountModel);
      System.out.println("MY_ACCOUNT: " + accountModel.getAccountNumber());

      // Add mock accounts for transfers
      bank.mockAccounts(new AccountModel("6101234567", "King"));
      bank.mockAccounts(new AccountModel("5129876543", "Jeff"));
      bank.mockAccounts(new AccountModel("3145556666", "Aquib"));
      
      boolean running = true;

      while (running) {

          ScreenUtil.clearScreen();
          CustomerMenuUI.show(bank, accountModel);

          int choice = scanner.nextInt();
          
          switch(choice) {
		          case 1:
		        	  System.out.print("Enter name: ");
	                    scanner.nextLine();
	                    String name = scanner.nextLine();

	                    AccountModel acc = bank.createAccount(accountModel.getAccountNumber(),name);

	                    System.out.println(ColorsUI.GREEN +
	                            "Account created! ID: " + acc.getAccountNumber() +
	                            ColorsUI.RESET);
	                    ScreenUtil.pause();
	                    break;

		          case 2:
		        	  System.out.print("Accounts!");
		              break;
		
		          case 3:
		
		              System.out.print("Account ID: ");
		              break;
		
		          case 4:
		
		              System.out.print("Account ID: ");
		              break;
		
		          case 5:
		
		              System.out.print("From Account: ");
		              int from = scanner.nextInt();
		
		              System.out.print("To Account: ");
		              int to = scanner.nextInt();
		
		              System.out.print("Amount: ");
		              double amount = scanner.nextDouble();
		
		             
		              break;
		
		          case 6:
		
		              System.out.print("Account ID: ");
		              int id = scanner.nextInt();
		              break;
		
		          case 7:
		              running = false;
		              break;
          }


      }

  }
}
