import java.util.Scanner;

public class LogAnalyzer
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter log file path: ");
        String fileName = sc.nextLine();

        LogCounter counter = new LogCounter();

        try
        {
            counter.analyzeFile(fileName);
            counter.printReport();
        }
        catch (Exception e)
        {
            System.out.println("An error occurred: " + e.getMessage());
        }

        sc.close();
    }
}