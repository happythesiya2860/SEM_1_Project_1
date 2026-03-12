import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        data[] b1 = new data[16];
        b1[0] = new data(); 
		b1[0].stockdata(null, 0);
        b1[1] = new data(); 
		b1[1].stockdata("RELINCEINDUSTRY", 1278.46);
        b1[2] = new data();
		b1[2].stockdata("TATAELEXY", 6098.45);
        b1[3] = new data(); 
		b1[3].stockdata("BAJAJ-AUTO", 8450.43);
        b1[4] = new data();
		b1[4].stockdata("TATAPOWER", 366.50);
        b1[5] = new data();
		b1[5].stockdata("IOC", 131.16);
        b1[6] = new data();
		b1[6].stockdata("TRENT", 5389.45);
        b1[7] = new data();
		b1[7].stockdata("IREDA", 205.60);
        b1[8] = new data();
		b1[8].stockdata("NHPC", 79.03);
        b1[9] = new data();
		b1[9].stockdata("WIPRO", 298.35);
        b1[10] = new data();
		b1[10].stockdata("IRFC", 142.47);
        b1[11] = new data();
		b1[11].stockdata("SUZLON", 57.35);
        b1[12] = new data(); 
		b1[12].stockdata("JIOFIN", 259.95);
        b1[13] = new data(); 
		b1[13].stockdata("PLATIND", 372.80);
        b1[14] = new data();
		b1[14].stockdata("AKUMS", 626);
        b1[15] = new data();
		b1[15].stockdata("ADANIPOWER", 773.95);

        open ob1 = new open();  
        funding ob2 = new funding();  
        searchstocks ob3 = new searchstocks();  
        buystocks ob4 = new buystocks();  
        sellstocks ob6 = new sellstocks(); 
        viewportfolio ob5 = new viewportfolio(); 
        ipo ob7 = new ipo();
        int choice;
        do {
            System.out.println("\nSelect an option:");
            System.out.println("1. Open Account");
            System.out.println("2. Add Funds");
            System.out.println("3. Search Stocks");
            System.out.println("4. Buy Stocks");
            System.out.println("5. View Portfolio");
            System.out.println("6. Sell Stocks");
            System.out.println("7. IPO");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ob1.info();  
                    break;
                case 2:
                    ob2.addfund();  
                    break;
                case 3:
                    ob3.search(b1);  
                    break;
                case 4:
                    System.out.println("Enter stock number to buy: ");
                    int stockNumber = sc.nextInt();
                    ob4.buy(stockNumber, b1, ob2); 
                    break;
                case 5:
                    ob5.portfolio();  
                    break;
                case 6:
                    ob6.sell(); 
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                    case 7 : ob7.ipoap();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7); 
    }
}


class data {
    String sname;
    double price;

    void stockdata(String name1, double price1) {
        sname = name1;
        price = price1;
    }
}


class open {
    Scanner sc = new Scanner(System.in);
    String name;
    String year;
    String add;
    String pan;
    String bacc;

    void info() {
        System.out.println("Enter Fullname: ");
        name = sc.nextLine();
        System.out.println("Enter year of birth (dd/mm/yyyy): ");
        year = sc.nextLine();
		System.out.println("Enter the aadhar number : ");
		add = sc.nextLine();
        
        pan();  
        bank();  
    }

   void pan (){
       
        System.out.println("Enter the pan number :");
        pan = sc.nextLine();
        if(pan.length()!=10){
            pan();
        }
        for(int i = 0 ;i<5 ;i++){
            if(pan.charAt(i)>='A'&&pan.charAt(i)<='Z'){

            }
            else {
                pan();
            }
        }
        for (int i = 5; i<9 ;i++){
            if (pan.charAt(i)>='1'&&pan.charAt(i)<='9'){
			
			}
            else {
                pan();
            }
        }
        for(int i =9 ; i<10 ;i++ ){
            if(pan.charAt(i)>='A'&&pan.charAt(i)<='Z'){

            }
            else {
                pan();
            }
        }
    }


    void bank() {
        System.out.println("Enter bank account number: ");
        bacc = sc.nextLine();
        System.out.println("Enter IFSC number: ");
        String ifsc = sc.nextLine();
        System.out.println("Enter bank account name: ");
        String name1 = sc.nextLine();
    }
}


class funding {
    double fund;

    void addfund() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount to add to fund (min 100 rupees): ");
        fund = sc.nextDouble();
        System.out.println("Fund added successfully.");
    }
}


class searchstocks {
    String bname;
    String choice;
    String s1 = "YES";
    String s2;
	int count121 = 0 ;
    void search(data[] b1) {
        Scanner sc = new Scanner(System.in);
        boolean s21 = false;  
        do {
			count121 = 0;
            System.out.println("Enter stock name to search:");
            bname = sc.next();
            for (int i = 0; i < 16; i++) {
                if (bname.equals(b1[i].sname)) {
                    s21 = true;
                    System.out.println("Stock found: " + b1[i].sname + " at price " + b1[i].price);
                    break;
                }
            }
            if (!s21) {
                System.out.println("Stock not found in the market.");
            }
            System.out.println("Do you want to search for another stock? (1 to continue, any other key to exit)");
			count121 = sc.nextInt();
        } while (count121 == 1);
    }
}


class buystocks {
	Scanner sc = new Scanner (System.in);
    int buyquantity;
    double buyprice;
    double investedprice;
    static data[] portfolio = new data[16];  
    static int[] quantities = new int[16];  
    static int count11 = 0;  

    void buy(int r, data[] b1, funding ob1) {
        if (r >= 0 && r < b1.length) {
            System.out.println("You want to buy " + b1[r].sname + " at price " + b1[r].price);
            System.out.println("Enter quantity to buy: ");
            buyquantity = sc.nextInt();
			if(buyquantity>0){
            investedprice = b1[r].price * buyquantity;
            if (investedprice > ob1.fund) {
                System.out.println("Insufficient funds.");
            } else {
                ob1.fund -= investedprice;
                System.out.println("Buy successful. Remaining balance: " + ob1.fund);

               
                portfolio[count11] = new data();
                portfolio[count11].stockdata(b1[r].sname, b1[r].price);
                quantities[count11] = buyquantity;
                count11++;
            }
			}
        } else {
            System.out.println("Invalid stock number.");
        }
    }

    
    static data[] getPortfolio() {
        return portfolio;
    }

    
    static int[] getQuantities() {
        return quantities;
    }
}


class sellstocks {
    void sell() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter stock name to sell: ");
        String stockName = sc.next();
        System.out.println("Enter quantity to sell: ");
        int quantity = sc.nextInt();

        boolean s25 = false;
        for (int i = 0; i < buystocks.count11; i++) {
            if (buystocks.getPortfolio()[i].sname.equals(stockName)) {
                s25 = true;
                if (buystocks.getQuantities()[i] >= quantity) {
                  
                    buystocks.getQuantities()[i] -= quantity;  
                    System.out.println("Sold " + quantity + " of " + stockName);
                    
                    double saleAmount = buystocks.getPortfolio()[i].price * quantity;
                    System.out.println("Sale successful. Amount: " + saleAmount);
                } else {
                    System.out.println("Not enough quantity in portfolio.");
                }
                break;
            }
        }
        if (!s25) {
            System.out.println("Stock not found in portfolio.");
        }
    }
}


class viewportfolio {
    void portfolio() {
        System.out.println("\nYour Portfolio:");
        if (buystocks.count11 == 0) {
            System.out.println("No stocks in portfolio.");
        } else {
            for (int i = 0; i < buystocks.count11; i++) {
                System.out.println("Stock: " + buystocks.getPortfolio()[i].sname + " | Price: " + buystocks.getPortfolio()[i].price + " | Quantity: " + buystocks.getQuantities()[i]);
            }
        }
    }
}

class ipo {
    void ipoap(){
        Scanner sc = new Scanner(System.in);
        int choice123;
        do{
        System.out.println("Enter your choice \n1.Open IPOs \n2.Upcoming IPOs \n3.Closed IPOs \n4.Exit");
        choice123 = sc.nextInt();
        ipo obj = new ipo();
        switch(choice123){
            case 1 : obj.openipo();
            break;
            case 2 : obj.upcomigipo();
            break ; 
            case 3 : obj.closeipo();
            break;
            case 4 :
            break;
            default : System.out.println("Invalid choice");
            break ;
        }
    }while(choice123!=4);
    }

    void openipo (){
        Scanner sc = new Scanner(System.in);
        int choice123;
        do{
        System.out.println("Enter your choice \n1.HEXAWARE TECHNOLOGIES LIMITED (MAINBOARD) \n2.L.K. MEHTA POLYMERS LIMITED(BSE SME) \n3.VOLER CAR LIMITED(BSE SME)\n4.Exit");
        choice123 = sc.nextInt();
        switch(choice123){
        case 1 : System.out.println("--------------------------------");
                 System.out.println();
                 System.out.println("HEXAWARE TECHNOLOGIS LIMITED(MAINBOARD)");
                 System.out.println();
                 System.out.println("Date : 23Feb - 25Feb ");
                 System.out.println();
                 System.out.println("Price : 674 - 708");
                 System.out.println();
                 System.out.println("Lot : 21");
                 System.out.println();
                 System.out.println("Allotment date : 26 Feb");
                 System.out.println();
                 System.out.println("Premium : 10%");
                 System.out.println();
                 System.out.println("Est. profit(retail) :1486 rs");
                 System.out.println();
                 System.out.println("Est. profit(HNI)    :20815 rs");
                 System.out.println();
                 System.out.println("IPO issue size : 8750 crores rs");
                 System.out.println();
                 System.out.println("Offer for sale : 8750 crores rs");
                 System.out.println("-----------------------------------------");
                 System.out.println();
                 System.out.println("If you want to apply for ipo than press 1 ");
                 int choice1234 = sc.nextInt();
                 if(choice1234==1){
                    System.out.println("Enter the upi id ");
                    sc.nextLine();
                    String upi = sc.nextLine();
                    int count122;
                    double bidprice;
                    do{
                        count122 = 0 ;
                    System.out.println("Enter the bid price between(674-708)");
                    bidprice = sc.nextDouble();
                    if(bidprice>=674 && bidprice <=708){

                    }
                    else {
                        count122++;
                    }
                    }while(count122!=0);
                    System.out.println("Enter the Lot");
                    int lot = sc.nextInt();
                    double totalipo = lot*bidprice*21;
                    System.out.println("Total amount : "+totalipo);
                 }
        break;
        case 2 : 
        System.out.println("--------------------------------");
        System.out.println();
        System.out.println("L.K. MEHTA POLYMERS LIMITED(BSE SME)");
        System.out.println();
        System.out.println("Date : 21Feb - 23Feb ");
        System.out.println();
        System.out.println("Price : 71");
        System.out.println();
        System.out.println("Lot : 1600");
        System.out.println();
        System.out.println("Allotment date : 25 Feb");
        System.out.println();
        System.out.println("Premium : 14%");
        System.out.println();
        System.out.println("Est. profit(PER LOT) :16000 rs");
        System.out.println();
        System.out.println("IPO issue size : 7.38 crores rs");
        System.out.println();
        System.out.println("Offer for sale : 7.38 crores rs");
        System.out.println("-----------------------------------------");
        System.out.println();
        System.out.println("If you want to apply for ipo than press 1 ");
        int choice12345 = sc.nextInt();
        if(choice12345==1){
           System.out.println("Enter the upi id ");
           sc.nextLine();
           String upi = sc.nextLine();
           int count123;
           System.out.println("Bid price is fix 78 rs");
           double bidprice = 78;
           System.out.println("Enter the Lot");
           int lot = sc.nextInt();
           double totalipo = lot*bidprice*1600;
           System.out.println("Total amount : "+totalipo);
        }
        break ;
        case 3 :
        System.out.println("--------------------------------");
        System.out.println();
        System.out.println("VOLER CAR LIMITED(NSE SME)");
        System.out.println();
        System.out.println("Date : 24Feb - 26Feb ");
        System.out.println();
        System.out.println("Price : 85 - 90");
        System.out.println();
        System.out.println("Lot : 1600");
        System.out.println();
        System.out.println("Allotment date : 28 Feb");
        System.out.println();
        System.out.println("Premium : 18%");
        System.out.println();
        System.out.println("Est. profit(PER LOT)    :14400 rs");
        System.out.println();
        System.out.println("IPO issue size : 27 crores rs");
        System.out.println();
        System.out.println("Offer for sale : 18 crores rs");
        System.out.println("-----------------------------------------");
        System.out.println();
        System.out.println("If you want to apply for ipo than press 1 ");
        int choice123456 = sc.nextInt();
        if(choice123456==1){
           System.out.println("Enter the upi id ");
           sc.nextLine();
           String upi = sc.nextLine();
           int count124;
           double bidprice;
           do{
               count124 = 0 ;
           System.out.println("Enter the bid price between(674-708)");
           bidprice = sc.nextDouble();
           if(bidprice>=85 && bidprice <=90){

           }
           else {
               count124++;
           }
           }while(count124!=0);
           System.out.println("Enter the Lot");
           int lot = sc.nextInt();
           double totalipo = lot*bidprice*1600;
           System.out.println("Total amount : "+totalipo);
        }
        break ;
        case 4 :
        break;
        default : System.out.println("Invalid choice"); 
        break;
    }
}while(choice123!=4);
    }

    void upcomigipo (){
        Scanner sc = new Scanner(System.in);
        int choice123;
        do{
        System.out.println("Enter your choice \n1.ARIS INFRA SOLUTIONS LIMITED (MAINBOARD) \n2.BEEZAASAN EXPOTECH LIMITED(BSE SME) \n3.MAXVOLT ENERGY INDUSTRIES LIMITED(BSE SME) \n4.Exit");
         choice123 = sc.nextInt();
        switch(choice123){
        case 1 : System.out.println("--------------------------------");
                 System.out.println();
                 System.out.println("ARIS INFRA SOLUTIONS LIMITED(MAINBOARD)");
                 System.out.println();
                 System.out.println("Date : 26Feb - 28Feb ");
                 System.out.println();
                 System.out.println("Price : 210- 222");
                 System.out.println();
                 System.out.println("Lot : 67");
                 System.out.println();
                 System.out.println("Allotment date : 1 March");
                 System.out.println();
                 System.out.println("Premium : 49%");
                 System.out.println();
                 System.out.println("Est. profit(retail) :7236 rs");
                 System.out.println();
                 System.out.println("Est. profit(HNI)    :101304 rs");
                 System.out.println();
                 System.out.println("IPO issue size : 600 crores rs");
                 System.out.println();
                 System.out.println("Offer for sale : 600 crores rs");
                 System.out.println("-----------------------------------------");
                 System.out.println();
                 System.out.println("If you want to apply for preipo than press 1 ");
                 int choice1234 = sc.nextInt();
                 if(choice1234==1){
                    System.out.println("Enter the upi id ");
                    sc.nextLine();
                    String upi = sc.nextLine();
                    int count122;
                    double bidprice;
                    do{
                        count122 = 0 ;
                    System.out.println("Enter the bid price between(210-222)");
                    bidprice = sc.nextDouble();
                    if(bidprice>=210 && bidprice <=222){

                    }
                    else {
                        count122++;
                    }
                    }while(count122!=0);
                    System.out.println("Enter the Lot");
                    int lot = sc.nextInt();
                    double totalipo = lot*bidprice*67;
                    System.out.println("Total amount : "+totalipo);
                 }
        break;
        case 2 : 
        System.out.println("--------------------------------");
        System.out.println();
        System.out.println("BEEZAASAN EXPOTECH LIMITED(BSE SME)");
        System.out.println();
        System.out.println("Date : 25Feb - 27Feb ");
        System.out.println();
        System.out.println("Price : 165 - 175");
        System.out.println();
        System.out.println("Lot : 800");
        System.out.println();
        System.out.println("Allotment date : 28 Feb");
        System.out.println();
        System.out.println("Premium : 7%");
        System.out.println();
        System.out.println("Est. profit(PER LOT) :9800 rs");
        System.out.println();
        System.out.println("IPO issue size : 59.93 crores rs");
        System.out.println();
        System.out.println("Offer for sale : 59.93 crores rs");
        System.out.println("-----------------------------------------");
        System.out.println();
        System.out.println("If you want to apply for preipo than press 1 ");
        int choice12345 = sc.nextInt();
        if(choice12345==1){
           System.out.println("Enter the upi id ");
           sc.nextLine();
           String upi = sc.nextLine();
           int count123;
           double bidprice;
           do{
               count123 = 0 ;
           System.out.println("Enter the bid price between(674-708)");
           bidprice = sc.nextDouble();
           if(bidprice>=165 && bidprice <=175){

           }
           else {
               count123++;
           }
           }while(count123!=0);
           System.out.println("Enter the Lot");
           int lot = sc.nextInt();
           double totalipo = lot*bidprice*800;
           System.out.println("Total amount : "+totalipo);
        }
        break ;
        case 3 :
        System.out.println("--------------------------------");
        System.out.println();
        System.out.println("MAXVOLT ENERGY LNDURIES(NSE SME)");
        System.out.println();
        System.out.println("Date : 25Feb - 27Feb ");
        System.out.println();
        System.out.println("Price : 171 - 180");
        System.out.println();
        System.out.println("Lot : 800");
        System.out.println();
        System.out.println("Allotment date : 28 Feb");
        System.out.println();
        System.out.println("Premium : 3%");
        System.out.println();
        System.out.println("Est. profit(PER LOT)    :4800 rs");
        System.out.println();
        System.out.println("IPO issue size : 54 crores rs");
        System.out.println();
        System.out.println("Offer for sale : 43.20 crores rs");
        System.out.println("-----------------------------------------");
        System.out.println();
        System.out.println("If you want to apply for preipo than press 1 ");
        int choice123456 = sc.nextInt();
        if(choice123456==1){
           System.out.println("Enter the upi id ");
           sc.nextLine();
           String upi = sc.nextLine();
           int count124;
           double bidprice;
           do{
               count124 = 0 ;
           System.out.println("Enter the bid price between(674-708)");
           bidprice = sc.nextDouble();
           if(bidprice>=171 && bidprice <=180){

           }
           else {
               count124++;
           }
           }while(count124!=0);
           System.out.println("Enter the Lot");
           int lot = sc.nextInt();
           double totalipo = lot*bidprice*800;
           System.out.println("Total amount : "+totalipo);
        }
        break ;
        case 4 :
        break;
        default : System.out.println("Invalid choice"); 
        break;
    }
}while(choice123!=4);
}

    void closeipo(){
        Scanner sc = new Scanner(System.in);
        int choice69 ;
        do{
        System.out.println("Enter your choice \n1.Elegans Interiors Limited(NSE SME) \n2.Ajax Engineering Limited (MAINBOARD) \n3.Chandan Healthcare Limited(NSE SME) \n4.Exit");
         choice69 = sc.nextInt();
        switch(choice69){
            case 1 :
                    System.out.println("-------------------");
                    System.out.println("Elegans Interiors Limited(NSE SME)");
                    System.out.println();
                    System.out.println("Premium : 34%");
                    System.out.println();
                    System.out.println("Allotment update will be shortly on link-in-time");
                    System.out.println("--------------------");
                    System.out.println();
            break;
            case 2 :
                    System.out.println("-------------------");
                    System.out.println("Ajax Engineering Limited (MAINBOARD)");
                    System.out.println();
                    System.out.println("Premium : 1%");
                    System.out.println();
                    System.out.println("Allotment update will be shortly on link-in-time");
                    System.out.println("--------------------");
                    System.out.println();
            break ;
            case 3 :
                    System.out.println("-------------------");
                    System.out.println("Chandan Healthcare Limited(NSE SME)");
                    System.out.println();
                    System.out.println("Premium : 3%");
                    System.out.println();
                    System.out.println("Allotment update will be shortly on link-in-time");
                    System.out.println("--------------------");
                    System.out.println();
            break ;
            case 4 :
            break;
            default : System.out.println("Invalid choice");
            break;
        }
    }while(choice69!=4);
    }
}
