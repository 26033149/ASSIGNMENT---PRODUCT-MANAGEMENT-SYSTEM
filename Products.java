/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication14;

/**
 *
 * @author mutshidzi makhaga
 * 26033149
 */
    
    import java.util.Scanner;

public class Products {
    Scanner uinput = new Scanner(System.in);
    
    
   
    String[] productCode = new String[100];
    String[] productName = new String[100];
    String[] category = new String[100];
    String[] warranty = new String[100];
    double[] price = new double[100];
    int[] stockLevel = new int[100];
  String[] supplier = new String[100];
    

   int count = 0;
 
 
 public void SaveProduct(ReportData product){
   productCode[count] = product.getProductCode();
   productName[count] = product.getProductName();
   category[count] = product.getCategory();
   warranty[count] = product.getWarranty();
   price[count] = product.getPrice();
   stockLevel[count] = product.getStockLevel();
   supplier[count] = product.getSupplier();
   count++;
 }
 
    
    public void DisplayMenu() {

        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String launch = uinput.nextLine();
        if (!launch.equals("1")){
            ExitApplication();
            return;
        }       
        
    int option;

    do {

        System.out.println("************************************");
        System.out.println("EXTREME IT PRODUCTS");
        System.out.println("************************************");

        System.out.println("1. Capture Product");
        System.out.println("2. Search Product");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Print Report");
        System.out.println("6. Exit");

        System.out.print("Choose an option: ");
        option = uinput.nextInt();
        uinput.nextLine();

        switch(option){

            case 1:
                CaptureProduct();
                break;

            case 2:
                SearchProduct();
                break;

            case 3:
                UpdateProduct();
                break;

            case 4:
                DeleteProduct();
                break;

            case 5:
                PrintReport();
                break;

            case 6:
                ExitApplication();
                break;

            default:
                System.out.println("Invalid option.");

        }

    } while(option != 6);

}
    public void CaptureProduct(){
   System.out.println("\n=== CAPTURE PRODUCT ===");

    System.out.print("Enter Product Code: ");
    
    String code = uinput.nextLine();

    System.out.print("Enter Product Name: ");
    String name = uinput.nextLine();

    
    int categoryChoice;

    do {

        System.out.println("\nSelect Product Category");
        System.out.println("1. Desktop Computer");
        System.out.println("2. Laptop");
        System.out.println("3. Tablet");
        System.out.println("4. Printer");
        System.out.println("5. Gaming Console");
        System.out.print("Category choice: ");

        categoryChoice = uinput.nextInt();
        uinput.nextLine();

        if(categoryChoice < 1 || categoryChoice > 5){
            System.out.println("Invalid Category. Please try 1-5.");
        }

    }while(categoryChoice < 1 || categoryChoice > 5);

    String categoryName = "";
    switch(categoryChoice){

        case 1:
            category[count] = "Desktop Computer";
            break;

        case 2:
            category[count] = "Laptop";
            break;

        case 3:
            category[count] = "Tablet";
            break;

        case 4:
            category[count] = "Printer";
            break;

        case 5:
            category[count] = "Gaming Console";
            break;
    }

    

    System.out.println("\nWarranty");
    System.out.println("1. 6 Months");
    System.out.println("2. 2 Years");
    System.out.print("please choose the warranty period (1 or 2): ");
    
    int warrantyChoice = uinput.nextInt();
    uinput.nextLine();
    String warr;
    if(warrantyChoice == 1) {
        warr = "6 months";
    } else {
        warr = "2 years";
    }

    
    

    System.out.print("Enter Product Price: ");
   double prodPrice = uinput.nextDouble();
   uinput.nextLine();

   

    System.out.print("Enter Stock Level: ");
    int prodStock = uinput.nextInt();
    uinput.nextLine();

    

    System.out.print("Enter Supplier: ");
    String sup = uinput.nextLine();

    ReportData newProduct = new ReportData(code, name, categoryName, warr, prodPrice, prodStock, sup);
    SaveProduct(newProduct);
    System.out.println("\nProduct successfully captured!\n");

}

public void SearchProduct(){
    System.out.println("\n==== SEARCH PRODUCT ====");
System.out.print("Enter Product Code to Search: ");
    String search = uinput.nextLine();

    boolean found = false;

    for(int i = 0; i < count; i++){

        if(productCode[i].equalsIgnoreCase(search)){

            System.out.println("\nPRODUCT FOUND");
            System.out.println("Code: " + productCode[i]);
            System.out.println("Name: " + productName[i]);
            System.out.println("Category: " + category[i]);
            System.out.println("Warranty: " + warranty[i]);
            System.out.println("Price: R" + price[i]);
            System.out.println("Stock: " + stockLevel[i]);
            System.out.println("Supplier: " + supplier[i]);

            found = true;
            break;
        }

    }

    if(!found){
        System.out.println("Product not found.");
    }

}

public void UpdateProduct(){
    System.out.println("\n==== UPDATE PRODUCT ====");
 System.out.print("Enter Product Code to Update: ");
    String search = uinput.nextLine();

    boolean found = false;

    for(int i = 0; i < count; i++){

        if(productCode[i].equalsIgnoreCase(search)){

            found = true;

            System.out.println("Product Found!");

            System.out.print("Update Warranty? (Y/N): ");
            String answer = uinput.nextLine();

            if(answer.equalsIgnoreCase("Y")){

                System.out.println("1. 6 Months");
                System.out.println("2. 2 Years");
                System.out.print("Please choose the warranty option (1 or 2): "); 
                int choice = uinput.nextInt();
                uinput.nextLine();

               if (choice == 1) {
                   warranty[i] = "6 months";
               } else {
                   warranty[i] = "2 years";
               }
               
                }

            }

            System.out.print("Update Price? (Y/N): ");
            

            if(uinput.nextLine().equalsIgnoreCase("Y")){

                System.out.print("Enter New Price: R");
                price[i] = uinput.nextDouble();
                uinput.nextLine();

            }

            System.out.print("Update Stock? (Y/N): ");
            if(uinput.nextLine().equalsIgnoreCase("Y")){
            
                System.out.print("Enter New Stock: ");
                stockLevel[i] = uinput.nextInt();
                uinput.nextLine();

            }

            System.out.println("Product Updated Successfully!");
                break;

        }

    

    if(!found){
        System.out.println("Product not found.");
}

}

public void DeleteProduct(){
    System.out.println("\n==== DELETE PRODUCT ====");
System.out.print("Enter Product Code to Delete: ");
    String search = uinput.nextLine();

    boolean found = false;

    for(int i = 0; i < count; i++){

        if(productCode[i].equalsIgnoreCase(search)){

            found = true;

            System.out.print("Do you want to delete this product? (Y/N): ");
            String answer = uinput.nextLine();

            if(answer.equalsIgnoreCase("Y")){

                for(int j = i; j < count - 1; j++){

                    productCode[j] = productCode[j + 1];
                    productName[j] = productName[j + 1];
                    category[j] = category[j + 1];
                    warranty[j] = warranty[j + 1];
                    price[j] = price[j + 1];
                    stockLevel[j] = stockLevel[j + 1];
                    supplier[j] = supplier[j + 1];

                }

                count--;

                System.out.println("Product Deleted Successfully!");

            }

            break;

        }

    }

    if(!found){
        System.out.println("Product not found.");
    }

}

public void PrintReport(){


    System.out.println("\n========== PRODUCT REPORT ==========");
double total = 0;

    for(int i = 0; i < count; i++){

        ReportData report = new ReportData(

                productCode[i],
                productName[i],
                category[i],
                warranty[i],
                price[i],
                stockLevel[i],
                supplier[i]

        );

        System.out.println("--------------------------------");
        System.out.println("Code      : " + report.getProductCode());
        System.out.println("Name      : " + report.getProductName());
        System.out.println("Category  : " + report.getCategory());
        System.out.println("Warranty  : " + report.getWarranty());
        System.out.println("Price     : R" + report.getPrice());
        System.out.println("Stock     : " + report.getStockLevel());
        System.out.println("Supplier  : " + report.getSupplier());

        total += report.getPrice();

    }

    System.out.println("--------------------------------");
    System.out.println("Total Products : " + count);
    System.out.println("Total Value    : R" + total);

    if(count > 0){
        System.out.println("Average Value  : R" + (total / count));
    }
}

public void ExitApplication(){
    
    System.out.println("\nThank you for using Extreme IT Products.");
    uinput.close();
    System.exit(0);

}

}

    

