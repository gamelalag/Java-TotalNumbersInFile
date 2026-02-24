import java.io.*;

public class ReadFileExample {
    public static void main(String[] args) throws FileNotFoundException {
       File file = new File("data/numbers.txt");
        int sum =0;
        try(BufferedReader  br = new BufferedReader(new FileReader(file))){
            String currentLine;
            while((currentLine= br.readLine())!= null){
                try{
                    int numbers = Integer.parseInt(currentLine.trim());
                    sum += numbers;
                }
                catch (NumberFormatException e){
                    System.out.println("bo qua dong loi " + currentLine);
                }
            }
            System.out.println(sum);
        }catch (NumberFormatException e){
        }catch (IOException e){
            System.out.println("loi khi doc file" +e.getMessage());
        }
    }
}
