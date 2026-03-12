package org.example;

import java.util.Scanner;

public class Menu {


    public String ActionInMenu(Scanner scanner){
        System.out.println("[menu] Enter action (add, list, search, count, exit,): ");
        String act =  scanner.nextLine();

        while (!act.equals("add") && !act.equals("list") && !act.equals("search") && !act.equals("count") && !act.equals("exit") && !act.equals("remove")){
            System.out.println("Action you choose is not at options, try again");
            act = scanner.nextLine();
        }
        return act;
    }

    public String searchingMenu(Scanner scanner){
        System.out.println("[search] Enter action ([number], back, again): ");
        String answer = scanner.nextLine();

        return answer;
    }

    public String contactMenu(Scanner scanner){
        System.out.println("[record] Enter action (edit, remove, menu): ");
        String answer = scanner.nextLine();

        return answer;
    }

}
