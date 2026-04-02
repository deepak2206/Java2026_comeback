package day1_miniProject;

import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		ArrayList<User> users = new ArrayList<User>();
		
		while(true)
		{
			System.out.println("\n1. Add User");
			System.out.println("2. View Users");
			System.out.println("3. Delete User");
			System.out.println("4. Exit");
			
			int choice = sc.nextInt();
			
			switch(choice)
			{
				case 1:
					System.out.println("Enter Id: ");
					int id = sc.nextInt();
					sc.nextLine();
				
					System.out.println("Enter Name: ");
					String name = sc.nextLine();
				
					users.add(new User(id, name));
					break;
				
				case 2:
					if(users.isEmpty())
						System.out.println("No users found");
					else
					for(User u : users)
						System.out.println(u.id + " - " + u.name);
					
					break;
					
				case 3:
					System.out.println("Enter User Id to delete: ");
					int deleteId = sc.nextInt();
					
					users.removeIf(u -> u.id == deleteId);
					System.out.println("User Deleted !");
					break;
					
				case 4:
					System.out.println("Exiting...");
					break;
					
				default:
					System.out.println("Invalid Choice");
			}
		}
	}
}
