import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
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
        List<Orders> order=new ArrayList<>(); 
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
                    sc.nextLine();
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
                    System.out.println("*******************");
                    System.out.println();
                }
                case 2->{
                    System.out.println("Restaurant's Special Menu");
                    for(int i=0;i<items.size();i++){
                        items.get(i).displayItem();
                    }
                    System.out.println("*******************");
                    System.out.println();
                }
                //Order
                case 3->{
                    System.out.println("Enter ID to order");
                    int check=sc.nextInt();
                    int doesExist=search(items, check);
                    if(doesExist==-1){
                        System.out.println("Item not found");
                        break;
                    }
                    System.out.println("Enter quantity:");
                    int quantity=sc.nextInt();
                    if(quantity<1){
                        System.out.println("Invalid quantity.");
                    }
                    else{
                        if(items.get(doesExist).getStock()>=quantity){
                            order.add(new Orders(check,quantity,items.get(doesExist).getPrice()));
                            items.get(doesExist).updateStock(quantity);
                        }
                        else System.out.println("Not enough Quantity!");
                    }
                    System.out.println("*******************");
                    System.out.println();
                }
                case 4->{
                    System.out.println("Enter item ID to restock:");
                    int check=sc.nextInt();
                    int doesExist=search(items, check);
                    if(doesExist==-1){
                        System.out.println("Item not found");
                    }
                    else{
                        System.out.println("Enter Quanity:");
                        int quantity=sc.nextInt();
                        if(quantity<1) System.out.println("Invalid Quantity");
                        else items.get(doesExist).addItems(quantity);
                    }
                    System.out.println("*******************");
                    System.out.println();
                }
                case 5->{
                    System.out.println("Enter ID to search:");
                    int check=sc.nextInt();
                    int doesExist=search(items, check);
                    if(doesExist==-1){
                        System.out.println("Item not found");
                    }
                    else{
                        items.get(doesExist).displayItem();
                    }
                    System.out.println("*******************");
                    System.out.println();
                }
                default->{
                    System.out.println("Invalid selection!!");
                    System.out.println("*******************");
                    System.out.println();
                }
            }
        }
        if(order.size()>0){
            int total=0;
            System.out.println("Your orders:");
            for(Orders o:order){
                int check=o.getID();
                int index=search(items, check);
                String name=items.get(index).getName();
                int price=o.getPrice();
                int quantity=o.getQuantity();
                int cost=price*quantity;
                System.out.println(name+" | "+price+"x"+quantity+" = "+cost);
                total+=cost;
            }
            System.out.println("Total Bill = $"+total);
            System.out.println("*******************");
            System.out.println();
        }
        sc.close();
    }
}