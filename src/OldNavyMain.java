import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class OldNavyMain {

	public static void main(String[] args) throws FileNotFoundException {
		ArrayListStack<Item> Ladies = new ArrayListStack<>();
		ArrayListStack<Item> Gentlemen = new ArrayListStack<>();
		ArrayListStack<Item> Kids = new ArrayListStack<>();
		ArrayListStack<Item> Elements = new ArrayListStack<>();
		
		File file = new File("C:\\Users\\guill\\OneDrive\\Archivos PC Acer 2\\CARTAS\\Documentos\\Eclipse folder\\Old navy\\Items2");
		
		Scanner scanner = new Scanner(file);
		
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			String[] newLine = line.split(", ");
			Item item = new Item(Integer.parseInt(newLine[0]), newLine[1], newLine[2], newLine[3], Integer.parseInt(newLine[4]), Double.parseDouble(newLine[5]));
			
			if (item.getCategory().equalsIgnoreCase("Ladies")) {
				Ladies.push(item);
			} else if (item.getCategory().equalsIgnoreCase("Gentlemen")) {
				Gentlemen.push(item);
			} else if (item.getCategory().equalsIgnoreCase("Kids")) {
				Kids.push(item);
			}
		}
		
		Scanner inputScanner = new Scanner(System.in);
		Scanner inputScanner2 = new Scanner(System.in);
		
		do {
			System.out.println("Welcome to Old Navy!");
			System.out.println("");
			System.out.println("Press '1' to check how many pieces of clothing there are, identified by their ID, including the ID.");
			System.out.println("Press '2' to print the store's inventory.");
			System.out.println("Press '3' to print the cost of the entire inventory.");
			System.out.println("Press '4' to sell items from the store.");
			System.out.println("Press '5' to exit.");
			
			int option = inputScanner.nextInt();
			
			switch (option) {
			// ... dentro de tu método main
			case 1:
			    int id;
			    System.out.println("Select which category you want to check the ID for.");
			    System.out.println("");
			    System.out.println("Press '1' for Ladies");
			    System.out.println("Press '2' for Gentlemen");
			    System.out.println("Press '3' for Kids");
			    int choice = inputScanner2.nextInt();
			    
			    ArrayListStack<Item> selectedStack = null;
			    switch(choice) {
			        case 1:
			            selectedStack = Ladies;
			            System.out.println("Ladies");
			            break;
			        case 2:
			            selectedStack = Gentlemen;
			            System.out.println("Gentlemen");
			            break;
			        case 3:
			            selectedStack = Kids;
			            System.out.println("Kids");
			            break;
			        default:
			            System.out.println("Invalid category selected.");
			            continue; // Go back to the main menu
			    }
			    
			    System.out.println("");
			    System.out.print("Enter the ID of the clothing item you want to check: ");
			    id = inputScanner.nextInt();

			    boolean found = false;
			    ArrayListStack<Item> tempStack = new ArrayListStack<>();
			    
			    // Search the selected stack
			    while (!selectedStack.isEmpty()) {
			        Item currentItem = selectedStack.pop();
			        tempStack.push(currentItem);
			        if (currentItem.getId() == id) {
			            System.out.println("ID: " + currentItem.getId() + ", Brand: " + currentItem.getBrand() + ", Type: " + currentItem.getType() + ", Quantity: " + currentItem.getQuantity() + ", Price p/u: " + currentItem.getPrice());
			            found = true;
			            break; // Stop searching once found
			        }
			    }
			    
			    // Restore the stack to its original state
			    while (!tempStack.isEmpty()) {
			        selectedStack.push(tempStack.pop());
			    }

			    if (!found) {
			        System.out.println("Item with ID " + id + " not found in this category.");
			    }
			    break;
			case 2:
				System.out.println("Ladies Inventory:");
				System.out.println(Ladies);
				
				System.out.println("Gentlemen Inventory:");
				System.out.println(Gentlemen);
				
				System.out.println("Kids Inventory:");
				System.out.println(Kids);
				break;
			case 3:
				System.out.println("You pressed 3");
				
				double ladiesCost = Ladies.calculateTotalPrice();
				double gentlemenCost = Gentlemen.calculateTotalPrice();
				double kidsCost = Kids.calculateTotalPrice();
				
				System.out.println("Total cost for Ladies: " + ladiesCost + "$");
				System.out.println("Total cost for Gentlemen: " + gentlemenCost + "$");
				System.out.println("Total cost for Kids: " + kidsCost + "$");
				System.out.println("");
				
				double totalSum = Double.sum(ladiesCost, gentlemenCost);
				double totalStoreCost = Double.sum(totalSum, kidsCost);
				System.out.println("Total store cost: " + totalStoreCost + "$");
				break;
				// ... dentro de tu método main
			case 4:
			    System.out.print("Enter the ID of the item you want to sell: ");
			    int itemId = inputScanner.nextInt();
			    System.out.print("Enter the quantity you want to sell: ");
			    int quantityToSell = inputScanner.nextInt();
			    
			    System.out.println("Select the item's category:");
			    System.out.println("");
			    System.out.println("1. Ladies");
			    System.out.println("2. Gentlemen");
			    System.out.println("3. Kids");
			    
			    int selectedCategory = inputScanner.nextInt();
			    ArrayListStack<Item> sellStack = null;

			    switch (selectedCategory) {
			        case 1:
			            sellStack = Ladies;
			            System.out.println("Ladies");
			            break;
			        case 2:
			            sellStack = Gentlemen;
			            System.out.println("Gentlemen");
			            break;
			        case 3:
			            sellStack = Kids;
			            System.out.println("Kids");
			            break;
			        default:
			            System.out.println("Invalid category.");
			            continue;
			    }
			    
			    boolean sellSuccess = false;
			    ArrayListStack<Item> tempSellStack = new ArrayListStack<>();

			    while (!sellStack.isEmpty()) {
			        Item currentItem = sellStack.pop();
			        if (currentItem.getId() == itemId) {
			            if (currentItem.getQuantity() >= quantityToSell) {
			                currentItem.setQuantity(currentItem.getQuantity() - quantityToSell);
			                System.out.println("Quantity sold successfully.");
			                sellSuccess = true;
			            } else {
			                System.out.println("Not enough units available to sell. " + currentItem.getQuantity() + " units remaining.");
			                sellSuccess = false; // Venta fallida
			            }
			        }
			        tempSellStack.push(currentItem);
			    }
			    
			    // Restore the stack
			    while (!tempSellStack.isEmpty()) {
			        sellStack.push(tempSellStack.pop());
			    }

			    if (!sellSuccess) {
			        System.out.println("Could not complete the sale. Item ID not found or invalid quantity.");
			    }
			    break;
			case 5:
				System.out.println("Exiting the program.");
				System.exit(0);
				break;
			default:
				System.out.println("Invalid option. Please try again.");
			}
			
			System.out.println("Do you want to end the program?");
			System.out.println("");
			System.out.println("Press 't' to close the program or any other key to continue using it: ");
			String response = inputScanner.next();
			if (response.equalsIgnoreCase("t")) {
				break;
			}
		} while (true);
		
		inputScanner.close();
		scanner.close();
		
		System.out.println("Thank you for using the Old Navy program!");
		System.out.println("");
		System.out.println("Come back whenever you want!");
	}
	
	private static void sum(double ladiesCost, double gentlemenCost, double kidsCost) {
		// TODO Auto-generated method stub
	}
}