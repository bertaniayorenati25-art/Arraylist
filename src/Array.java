import java.util.ArrayList;
import java.util.Scanner;


class Item {
    String name;
    int price;
    int qty;
    int subtotal;
     

    public Item (String name, int price , int qty){
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.subtotal= price * qty;

    }

    }

    public class Array {
        public static void main(String[] args) {
            Scanner sc = new Scanner (System.in);
            ArrayList<Item> list = new ArrayList <>();
           String choice ;
           do {
            System.out.print("Enter item name:");
            String name = sc.nextLine();
            System.out.print("Enter price:");
            int price = sc.nextInt();
            System.out.print("Enter Quantity:");
            int qty = sc.nextInt();
            sc.nextLine();//clear buffer
            
            list.add(new Item (name,price,qty));
            System.out.print ("do you want to add more Items?(yes/no):");
            choice = sc.nextLine();
           }while (choice.equalsIgnoreCase("yes"));
           //print receipt
           System.out.println ("No Item\t     Price\t Qty\t  Subtotal");
           System.out.println("-----------------------------------------");
            int total = 0;
            int no = 1;
            for (Item i : list) {
                System.out.printf("%d. %-10s %d\t %d\t %d\n",no,i.name,i.price,i.qty,i.subtotal);
                total +=i.subtotal;
                no++;

            }
           System.out.println("---------------------------------------");
           System.out.println("Total"   + total);

           sc.close();

           }
        }
    


