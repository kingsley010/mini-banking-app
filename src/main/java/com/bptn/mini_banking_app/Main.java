package com.bptn.mini_banking_app;

import java.util.Scanner;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.ui.MenuUI;
import com.bptn.mini_banking_app.util.ScreenUtils;

public class Main {

  public static void main(String[] args) {

      Scanner scanner = new Scanner(System.in);
      BankService bank = new BankService();

      boolean running = true;

      while (running) {

          ScreenUtils.clearScreen();
          MenuUI.showMainMenu();

          int choice = scanner.nextInt();
          
          switch(choice) {
		          case 1:
		              System.out.print("Enter owner name: ");
		              scanner.nextLine();
		              String name = scanner.nextLine();
		
		             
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
