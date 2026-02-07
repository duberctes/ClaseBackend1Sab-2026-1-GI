package costumersystem;

import java.util.Scanner;

public class SellingSystem {

    static Scanner sc = new Scanner(System.in);


    //Product Atributes

    static int id;
    static String description;
    static double price;
    static int quantity;
    static boolean state;

    public static void main(String[] args) {
        createProducts();
        getProducts();
        System.out.println("ingree el id del producto a actualizar");
        int id = sc.nextInt();
        sc.nextLine();
        updateProducts(id);
        deleteProducts();






    }

    // Class Methods

    public static void  createProducts(){

        System.out.println("Ingrese el ide del producto");
        id = sc.nextInt();
        sc.nextLine();
        System.out.println("ingrese la descripcion del producto");
        description = sc.nextLine();
        System.out.println("Ingrese el precio del producto");
        price = sc.nextDouble();
        sc.nextLine();
        System.out.println("ingrese la cantidad");
        quantity = sc.nextInt();
        sc.nextLine();
        System.out.println("ingrese el estado del producto");
        sc.nextBoolean();


    }

    public static void getProducts(){

        System.out.println("id: " + id + "\n" +
                "Description: " + description + "\n" +
                "price " + price + "\n" +
                "Quantity: " + quantity + "\n" +
                "state: " + "\n") ;
    }

    public static void  updateProducts(int findId){

        if(findId== id){
            System.out.println("Ingrese el ide del producto");
            id = sc.nextInt();
            sc.nextLine();
            System.out.println("ingrese la descripcion del producto");
            description = sc.nextLine();
            System.out.println("Ingrese el precio del producto");
            price = sc.nextDouble();
            sc.nextLine();
            System.out.println("ingrese la cantidad");
            quantity = sc.nextInt();
            sc.nextLine();
            System.out.println("ingrese el estado del producto");
            sc.nextBoolean();

        }else {
            System.out.println("producto no encontrado");
        }

        public static void  deleteProducts(int deleteId){

            if(deleteId == id){
                id = 0;
                description = " ";
                price = 0.0;
                quantity = 0;
                state = false;

            }else {
                System.out.println("Id no encontrado");
            }
        }
    }








    }
