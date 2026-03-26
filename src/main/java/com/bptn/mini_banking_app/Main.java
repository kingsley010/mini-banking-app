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


      }

  }
}
