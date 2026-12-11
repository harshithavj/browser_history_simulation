package browser_url;
import java.util.*;

import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class BrowserHistorySimulation {
	LinkedList<String> list = new LinkedList<>();
    Scanner scanner = new Scanner(System.in);
    ListIterator<String> listItr = list.listIterator();
    
    String currentPage = null;

    void visitPage(String url) {
    	
    	while (listItr.hasNext()) {
    	    listItr.next();
    	    listItr.remove();
    	}
    	
        listItr.add(url);
        currentPage = url;
        System.out.println("Visited " + url);
    }
    
    
    public static void main(String[] args) {

 
        System.out.println("************************");
        System.out.println("Browser History Simulation");
        System.out.println("************************");

        System.out.println("\n ------ Browser Menu------");
        System.out.println("1. Visit new page");
        System.out.println("2. Go Back");
        System.out.println("3. Go Forward");
        System.out.println("4. Show Current Page");
        System.out.println("4. Exit");
        
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Enter URL : ");
                String url = scanner.nextLine();
                browser.visitPage(url);
                break;
        }
}
}