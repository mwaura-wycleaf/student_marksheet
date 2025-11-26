import java.util.Scanner;

public class Marksheet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ---------------- TITLE BLOCK ----------------
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tDedan Kimathi University of Technology");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tSchool of Computer Science and IT");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tDepartment of Computer Science");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAcademic Year: 2024/2025");
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tSTUDENT MARKSHEET (SECOND YEAR RESULTS)");


        // ---------------- STUDENT 1 ----------------
        System.out.print("Enter Student 1 Registration Number: ");
        String reg1 = input.nextLine();
        System.out.print("Enter Student 1 Full Name: ");
        String name1 = input.nextLine();

        System.out.println("Enter marks for 7 units:");
        System.out.print("CCS 2211: "); int unit11 = input.nextInt();
        System.out.print("CCS 2212: "); int unit12 = input.nextInt();
        System.out.print("CCS 2213: "); int unit13 = input.nextInt();
        System.out.print("CCS 2214: "); int unit14 = input.nextInt();
        System.out.print("CCS 2215: "); int unit15 = input.nextInt();
        System.out.print("CCS 2216: "); int unit16 = input.nextInt();
        System.out.print("CCS 2217: "); int unit17 = input.nextInt();
        input.nextLine();

        int total1 = unit11 + unit12 + unit13 + unit14 + unit15 + unit16 + unit17;
        double avg1 = total1 / 7.0;

        // ---------------- STUDENT 2 ----------------
        System.out.print("Enter Student 2 Registration Number: ");
        String reg2 = input.nextLine();
        System.out.print("Enter Student 2 Full Name: ");
        String name2 = input.nextLine();

        System.out.println("Enter marks for 7 units:");
        System.out.print("CCS 2211: "); int unit21 = input.nextInt();
        System.out.print("CCS 2212: "); int unit22 = input.nextInt();
        System.out.print("CCS 2213: "); int unit23 = input.nextInt();
        System.out.print("CCS 2214: "); int unit24 = input.nextInt();
        System.out.print("CCS 2215: "); int unit25 = input.nextInt();
        System.out.print("CCS 2216: "); int unit26 = input.nextInt();
        System.out.print("CCS 2217: "); int unit27 = input.nextInt();
        input.nextLine();

        int total2 = unit21 + unit22 + unit23 + unit24 + unit25 + unit26 + unit27;
        double avg2 = total2 / 7.0;

        // ---------------- SAMPLE STUDENT 3 ----------------
        System.out.print("Enter Student 3 Registration Number: ");
        String reg3 = input.nextLine();
        System.out.print("Enter Student 3 Full Name: ");
        String name3 = input.nextLine();

        System.out.println("Enter marks for 7 units:");
        System.out.print("CCS 2211: "); int unit31 = input.nextInt();
        System.out.print("CCS 2212: "); int unit32= input.nextInt();
        System.out.print("CCS 2213: "); int unit33 = input.nextInt();
        System.out.print("CCS 2214: "); int unit34 = input.nextInt();
        System.out.print("CCS 2215: "); int unit35 = input.nextInt();
        System.out.print("CCS 2216: "); int unit36 = input.nextInt();
        System.out.print("CCS 2217: "); int unit37 = input.nextInt();
        input.nextLine();
        int total3 = unit31 + unit32 + unit33 + unit34 + unit35 + unit36 + unit37;
        double avg3 = total3 / 7.0;

        // ---------------- SAMPLE STUDENT 4 ----------------
        System.out.print("Enter Student 4 Registration Number: ");
        String reg4 = input.nextLine();
        System.out.print("Enter Student 4 Full Name: ");
        String name4 = input.nextLine();

        System.out.println("Enter marks for 7 units:");
        System.out.print("CCS 2211: "); int unit41 = input.nextInt();
        System.out.print("CCS 2212: "); int unit42 = input.nextInt();
        System.out.print("CCS 2213: "); int unit43 = input.nextInt();
        System.out.print("CCS 2214: "); int unit44 = input.nextInt();
        System.out.print("CCS 2215: "); int unit45 = input.nextInt();
        System.out.print("CCS 2216: "); int unit46 = input.nextInt();
        System.out.print("CCS 2217: "); int unit47 = input.nextInt();
        input.nextLine();
        int total4 = unit41 + unit42 + unit43 + unit44 + unit45 + unit46 + unit47;
        double avg4 = total4 / 7.0;

        // ---------------- SAMPLE STUDENT 5 ----------------
        System.out.print("Enter Student 5 Registration Number: ");
        String reg5 = input.nextLine();
        System.out.print("Enter Student 5 Full Name: ");
        String name5 = input.nextLine();

        System.out.println("Enter marks for 7 units:");
        System.out.print("CCS 2211: "); int unit51 = input.nextInt();
        System.out.print("CCS 2212: "); int unit52 = input.nextInt();
        System.out.print("CCS 2213: "); int unit53 = input.nextInt();
        System.out.print("CCS 2214: "); int unit54 = input.nextInt();
        System.out.print("CCS 2215: "); int unit55 = input.nextInt();
        System.out.print("CCS 2216: "); int unit56 = input.nextInt();
        System.out.print("CCS 2217: "); int unit57 = input.nextInt();
        input.nextLine();
        int total5 = unit51 + unit52 + unit53 + unit54 + unit55 + unit56 + unit57;
        double avg5 = total5 / 7.0;

        // ---------------- FINAL OUTPUT TABLE ----------------
        System.out.println();
        System.out.println("                     Student Score Sheet");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        System.out.printf("%-34s %-20s %-10s %-10s %-10s %-10s %-10s %-10s %-10s %-10s %-10s %-10s %-10s%n",
                "Reg No", "Full Name", "CCS 2211","CCS 2212","CCS 2213","CCS 2214","CCS 2215","CCS 2216","CCS 2217",
                "TOTAL", "AVERAGE", "STATUS","GRADE");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-23s %-24s %-20d %-19d %-18d %-17d %-18d %-17d %-14d %-17d %-8.2f %-8s%n",
                reg1, name1, unit11,unit12,unit13,unit14,unit15,unit16,unit17, total1, avg1, "");

        System.out.printf("%-23s %-24s %-20d %-19d %-18d %-17d %-18d %-17d %-14d %-17d %-8.2f %-8s%n",
                reg2, name2, unit21,unit22,unit23,unit24,unit25,unit26,unit27, total2, avg2, "");

        System.out.printf("%-23s %-24s %-20d %-19d %-18d %-17d %-18d %-17d %-14d %-17d %-8.2f %-8s%n",
                reg3, name3, unit31,unit32,unit33,unit34,unit35,unit36,unit37, total3, avg3, "");

        System.out.printf("%-23s %-24s %-20d %-19d %-18d %-17d %-18d %-17d %-14d %-17d %-8.2f %-8s%n",
                reg4, name4, unit41,unit42,unit43,unit44,unit45,unit46,unit47, total4, avg4, "");

        System.out.printf("%-23s %-24s %-20d %-19d %-18d %-17d %-18d %-17d %-14d %-17d %-8.2f %-8s%n",
                reg5, name5, unit51,unit52,unit53,unit54,unit55,unit56,unit57, total5, avg5, "");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        input.close();
    }
}
