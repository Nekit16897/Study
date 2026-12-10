import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class task {
    public static void main(String[] args) throws FileNotFoundException {
        List<Integer> test = readFromFile("test.txt");
        List<Integer> res = new ArrayList<>();
        res = createNewList(test,5);
        writeToFile(res,"out.txt");
    }
    public static List<Integer> createNewList(List<Integer> list, int n){
        List<Integer> res = list.stream().distinct().sorted().limit(n).toList();
        return res;
    }
    public static void writeToFile(List<Integer> arr,String fileName) throws FileNotFoundException {
        PrintWriter writer = new PrintWriter(fileName);
        writer.print(arr);
        writer.close();
    }
    public static List<Integer> readFromFile(String filename) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(filename));
        List<String> temp = List.of(scanner.nextLine().strip().split(" "));
        List<Integer> result = new ArrayList<>();
        for(int i=0;i< temp.size();i++){
            result.add(Integer.parseInt(temp.get(i)));
        }
        return result;
    }


}
