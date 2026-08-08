import java.util.Scanner;
public class Main{
    public static int search(List<Menu> items,int check){
        for(int i=0;i<items.size();i++){
            if(check==items.get(i).getID()) return i;
        }
        return -1;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        List<Menu> items=new ArrayList<Menu>();
        System.out.println("Welcome to Mohit's Restaurant!!");
        while(true){
            System.out.println("Choose:");
            System.out.println("1. Add menu items");
            System.out.println("2. Display Menu");
            System.out.println("3. Order an item");
            System.out.println("4. Restock an item");
            System.out.println("5. Search an item");
            System.out.println("6. Exit");
            System.out.println();
            System.out.println("Enter your selection (1-6):");
            int choice=sc.nextInt();
            if(choice==6) break;
            switch(choice){
                case 1->{
                    System.out.println("Enter item ID: ");
                    int ID=sc.nextInt();
                    if(ID<0){
                        System.out.println("Invalid ID. Please try again!!");
                        break;
                    }
                    System.out.println("Enter item name:");
                    String name=sc.nextLine();
                    System.out.println("Enter price of item: ");
                    int price=sc.nextInt();
                    if(price<0){
                        System.out.println("Invalid Price. Please try again!!");
                        break;
                    }
                    System.out.println("Enter available stock:");
                    int stock=sc.nextInt();
                    if(stock<0){
                        System.out.println("Invalid stock. Please try again!!");
                        break;
                    }
                    items.add(new Menu(ID,name,price,stock));
                    System.out.println("Item added to menu successfully.");
                }
                case 2->{
                    displayMenu(List<Menu> items);
                }
                case 3->{

                }
                case 4->{
                    System.out.println("Enter item ID to restock:");
                    int check=sc.nextInt();
                    int doesExist=search(items, check);
                    if(doesExist==-1){
                        System.out.println("Item not found");
                        break;
                    }
                    else{
                        System.out.println("Enter Quanity:");
                        int quantity=sc.nextInt();
                        list.get(doesExist).addItems(quantity);
                    }
                }
                case 5->{
                    System.out.println("Enter ID to search:");
                    int check=sc.nextInt();
                    int doesExist=search(items, check);
                    if(doesExist==-1){
                        System.out.println("Item not found");
                        break;
                    }
                    else{
                        list.get(doesExist).displayItem();
                    }
                }
                default->{
                    System.out.println("Invalid selection!!");
                }
            }
        }
    }
}