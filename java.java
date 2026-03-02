import java.util.Scanner;

public class prj {


    static String bookname[] = new String[100];
    static String author[] = new String[100];
    static String publisher[] = new String[100];
    static int IBAn[] = new int[100];
    static int Publishingyear[] = new int[100];
    static int Edition[] = new int[100];
    static float price[] = new float[100];
    static int totalquantity[] = new int[100];
    static int Availablequantity[] = new int[100];


    static int rollno[] = new int[100];
    static String stdname[] = new String[100];
    static char gender[] = new char[100];
    static int age[] = new int[100];


    static int bookCount = 10;
    static int studentCount = 10;

     static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {


        bookname[0] = "Pakistan Studies"; author[0] = "Ikram Rabbani"; publisher[0] = "Oxford Pakistan";
        IBAn[0] = 1001; Publishingyear[0] = 2020; Edition[0] = 3; price[0] = 550.0f; totalquantity[0] = 5; Availablequantity[0] = 3;

        bookname[1] = "Urdu Adab"; author[1] = "Ashfaq Ahmed"; publisher[1] = "Ferozsons";
        IBAn[1] = 1002; Publishingyear[1] = 2018; Edition[1] = 2; price[1] = 620.0f; totalquantity[1] = 6; Availablequantity[1] = 5;

        bookname[2] = "Islamiat"; author[2] = "Dr. Hamidullah"; publisher[2] = "Ilmi Kitab Khana";
        IBAn[2] = 1003; Publishingyear[2] = 2019; Edition[2] = 1; price[2] = 480.0f; totalquantity[2] = 4; Availablequantity[2] = 3;

        bookname[3] = "Mathematics"; author[3] = "Dr. Ahmed Khan"; publisher[3] = "Karachi Press";
        IBAn[3] = 1004; Publishingyear[3] = 2021; Edition[3] = 2; price[3] = 700.0f; totalquantity[3] = 7; Availablequantity[3] = 6;

        bookname[4] = "Computer Science"; author[4] = "Ali Raza"; publisher[4] = "Lahore Tech";
        IBAn[4] = 1005; Publishingyear[4] = 2022; Edition[4] = 1; price[4] = 950.0f; totalquantity[4] = 8; Availablequantity[4] = 8;

        bookname[5] = "English Grammar"; author[5] = "Wren and Martin"; publisher[5] = "S Chand";
        IBAn[5] = 1006; Publishingyear[5] = 2017; Edition[5] = 4; price[5] = 680.0f; totalquantity[5] = 6; Availablequantity[5] = 4;

        bookname[6] = "Physics"; author[6] = "Resnick Halliday"; publisher[6] = "Wiley";
        IBAn[6] = 1007; Publishingyear[6] = 2019; Edition[6] = 2; price[6] = 880.0f; totalquantity[6] = 5; Availablequantity[6] = 3;

        bookname[7] = "Chemistry"; author[7] = "O Level Team"; publisher[7] = "Oxford";
        IBAn[7] = 1008; Publishingyear[7] = 2018; Edition[7] = 1; price[7] = 760.0f; totalquantity[7] = 4; Availablequantity[7] = 2;

        bookname[8] = "Biology"; author[8] = "Neil Campbell"; publisher[8] = "Pearson";
        IBAn[8] = 1009; Publishingyear[8] = 2020; Edition[8] = 3; price[8] = 820.0f; totalquantity[8] = 6; Availablequantity[8] = 5;

        bookname[9] = "Statistics"; author[9] = "Murray Spiegel"; publisher[9] = "McGraw Hill";
        IBAn[9] = 1010; Publishingyear[9] = 2016; Edition[9] = 2; price[9] = 590.0f; totalquantity[9] = 5; Availablequantity[9] = 4;



        rollno[0] = 101; stdname[0] = "Ali Khan"; gender[0] = 'M'; age[0] = 18;
        rollno[1] = 102; stdname[1] = "Sara Ahmed"; gender[1] = 'F'; age[1] = 19;
        rollno[2] = 103; stdname[2] = "Ahmed Raza"; gender[2] = 'M'; age[2] = 18;
        rollno[3] = 104; stdname[3] = "Hina Shah"; gender[3] = 'F'; age[3] = 20;
        rollno[4] = 105; stdname[4] = "Owais Malik"; gender[4] = 'M'; age[4] = 21;
        rollno[5] = 106; stdname[5] = "Ayesha Siddiqui"; gender[5] = 'F'; age[5] = 19;
        rollno[6] = 107; stdname[6] = "Zain Ali"; gender[6] = 'M'; age[6] = 20;
        rollno[7] = 108; stdname[7] = "Maryam Khan"; gender[7] = 'F'; age[7] = 18;
        rollno[8] = 109; stdname[8] = "Hamza Shah"; gender[8] = 'M'; age[8] = 22;
        rollno[9] = 110; stdname[9] = "Fatima noor"; gender[9] = 'F'; age[9] = 21;





for (int i=1;i<19938;i++){


    System.out.println("press 1 for issue book");
    System.out.println("2 for returning book");
    System.out.println("3 for viewing books ");
    System.out.println("4 for viewing students data");
    System.out.println("e,E for exit");

    char choice = sc.next().charAt(0);


    switch (choice) {

        case '1':
            Issuingbook();
            break;

        case '2':
            returningbook();
            break;

        case '3':
            displybook();
            break;

        case '4':
            displaystd();
            break;

        case 'e':
        case 'E':
            i = 19938;
            System.out.println("program exited");
            break;

        default:
            System.out.println("enter valid request");
    }
}




    }

    public static void Issuingbook() {

        System.out.println("Enter your Student ID:");
        int id = sc.nextInt();


        boolean studentfound = false;
        for (int s = 0; s < studentCount; s++) {
            if (rollno[s] == id) {
                studentfound = true;
                break;
            }
        }

        if (!studentfound) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Enter IBAn of book you want to get:");
        int Iban = sc.nextInt();


        for (int i = 0; i < bookCount; i++) {

            if (IBAn[i] == Iban) {

                if (Availablequantity[i] <= 1) {
                    System.out.println("Book is nOT available.");
                    return;
                }


                Availablequantity[i]--;

                System.out.println("Book issued successfully!");
                System.out.println("Book Details");
                System.out.println("Book name         : " + bookname[i]);
                System.out.println("Author            : " + author[i]);
                System.out.println("Publisher         : " + publisher[i]);
                System.out.println("ISBn              : " + IBAn[i]);
                System.out.println("Publishing Year   : " + Publishingyear[i]);
                System.out.println("Edition           : " + Edition[i]);
                System.out.println("Price             : " + price[i]);
                System.out.println("Total Quantity    : " + totalquantity[i]);
                System.out.println("Available Quantity: " + Availablequantity[i]);

                return;
            }
        }

        System.out.println("Book with this IBAn not found");
    }

    public static void returningbook() {

        System.out.println("Enter your student ID");
        int stdid = sc.nextInt();

        boolean studentfound = false;

        for (int s = 0; s < studentCount; s++) {
            if (rollno[s] == stdid) {
                studentfound = true;

            }
        }

        if (studentfound==false) {
            System.out.println("Student not found");
            return;
        }

        System.out.println("Enter IBAn of book you want to return");
        int Iban = sc.nextInt();

        for (int i = 0; i < bookCount; i++) {

            if (IBAn[i] == Iban) {

                if (Availablequantity[i] < totalquantity[i]) {
                    Availablequantity[i] = Availablequantity[i] + 1;
                    System.out.println("Book returned");
                    System.out.println("Available quantity: " + Availablequantity[i]);
                } else {
                    System.out.println("All copies already returned");
                }
                return;
            }
        }

        System.out.println("Book not found");
    }

    public static void displybook() {

        for (int i = 0; i < bookCount - 1; i++) {
            for (int j = 0; j < bookCount - i - 1; j++) {

                if (IBAn[j] > IBAn[j + 1]) {

                    int tempIban = IBAn[j];
                    IBAn[j] = IBAn[j + 1];
                    IBAn[j + 1] = tempIban;

                    String tname = bookname[j];
                    bookname[j] = bookname[j + 1];
                    bookname[j + 1] = tname;

                    String tauthor = author[j];
                    author[j] = author[j + 1];
                    author[j + 1] = tauthor;

                    String tpub = publisher[j];
                    publisher[j] = publisher[j + 1];
                    publisher[j + 1] = tpub;

                    int tyear = Publishingyear[j];
                    Publishingyear[j] = Publishingyear[j + 1];
                    Publishingyear[j + 1] = tyear;

                    int tEdition = Edition[j];
                    Edition[j] = Edition[j + 1];
                    Edition[j + 1] = tEdition;

                    float tprice = price[j];
                    price[j] = price[j + 1];
                    price[j + 1] = tprice;

                    int ttotal = totalquantity[j];
                    totalquantity[j] = totalquantity[j + 1];
                    totalquantity[j + 1] = ttotal;

                    int tavail = Availablequantity[j];
                    Availablequantity[j] = Availablequantity[j + 1];
                    Availablequantity[j + 1] = tavail;
                }
            }
        }

        for (int i = 0; i < bookCount; i++) {
            System.out.println("book name: " + bookname[i]);
            System.out.println("author: " + author[i]);
            System.out.println("publisher: " + publisher[i]);
            System.out.println("iban: " + IBAn[i]);
            System.out.println("publishing year: " + Publishingyear[i]);
            System.out.println("edition: " + Edition[i]);
            System.out.println("price: " + price[i]);
            System.out.println("total quantity: " + totalquantity[i]);
            System.out.println("available quantity: " + Availablequantity[i]);
            System.out.println();
        }
    }

    public static void displaystd() {
       
        for (int i =0;i<studentCount-1;i++){

            for (int j=0;j<studentCount-i-1;j++){

                if(age[j]>age[j+1]){


                    int temp = age[j];
                    age[j] = age[j + 1];
                    age[j + 1] = temp;



                    String  tname = stdname[j];
                    stdname[j]=stdname[j+1];
                    stdname[j+1]= tname;


                    char tgen= gender[j];
                    gender[j]=gender[j+1];
                    gender[j+1]= tgen;


                    int troll =rollno[j];
                    rollno[j]=rollno[j+1];
                    rollno[j+1]= troll;
                }

            }


        }

        System.out.println("Student Details (Sorted by Age)");
        for (int i = 0; i < studentCount; i++) {
            System.out.println("Name   : " + stdname[i]);
            System.out.println("RollNo : " + rollno[i]);
            System.out.println("Gender : " + gender[i]);
            System.out.println("Age    : " + age[i]);
            System.out.println();
          }

    }



}
`