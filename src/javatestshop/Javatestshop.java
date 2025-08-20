package javatestshop;

import java.util.*;
public class Javatestshop {
        static int option;
        static String condition;
    public static void main(String[] args) {
        Scanner scan2=new Scanner(System.in);
      
       
        do{
        System.out.println("1. Buy Products");
        System.out.println("2. View Products");
        System.out.println("3. Update products");
        System.out.println("4. Delete products");
        System.out.println("Enter option: ");
        option=scan2.nextInt();
        Javatestshop item=new Javatestshop();
        switch(option){
            case 1:
                item.item1();
                break;
            case 2:
                item.item2();
                break;
        }
        
     System.out.println("Continue?: ");
     condition=scan2.next();
    }
        while(condition.equalsIgnoreCase("yes"));
}
    static String[] name=new String[100];
    static int[] price=new int[100];
    static int[] quantity=new int[100];
    static int[] id=new int[100];
    static float totalprice, overallprice;
    static int np, z, count;
    void item1(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter number of products: ");
        np=scan.nextInt();
        for(z=0; z<np; z++){
            id[count]=1000+count+1;
            System.out.println("Enter name: ");
            name[count]=scan.next();
            System.out.println("Enter price: ");
            price[count]=scan.nextInt();
            System.out.println("Enter quantity: ");
            quantity[count]=scan.nextInt();
            count++;
            totalprice=price[z]*quantity[z];
            if(condition=="yes"){
                totalprice=0;
            }
            System.out.println("--------------------");
            System.out.println(totalprice);
            System.out.println("--------------------");
            overallprice+=totalprice;
        }
        System.out.println(overallprice);
    }
    void item2(){
        for(z=0; z<count; z++){
        System.out.println(id[z]+" "+name[z]+" "+price[z]+" "+quantity[z]);
        }
    }
}