import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class LogCounter
{
    private int errorCount;
    private int warningCount;
    private int infoCount;

    public LogCounter()
    {
        errorCount = 0;
        warningCount = 0;
        infoCount = 0;
    }

    public void analyzeFile(String fileName) throws IOException
    {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName)))
        {
            String line;
            while ((line = br.readLine()) != null)
            {
                countLine(line);
            }
        }
        catch (FileNotFoundException e)
        {
            throw new IOException("File not found: " + fileName);
        }
    }

    private void countLine(String line)
    {
        if (line.contains("ERROR"))
        {
            errorCount++;
        }
        else if (line.contains("WARNING"))
        {
            warningCount++;
        } else if (line.contains("INFO"))
        {
            infoCount++;
        }
    }

    public void printReport()
    {
        System.out.println("Errors: " + errorCount);
        System.out.println("Warnings: " + warningCount);
        System.out.println("Info: " + infoCount);
    }
}