import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class task8 {

    public static void main(String[] args) throws FileNotFoundException {


    }
    public static boolean neUbivaet(int[] array){
        for(int i=0;i<array.length-1;i++){
            if (array[i+1]<array[i]) return false;
        }
        return true;
    }
    public static int[][] solution(int[][] array){
        int index =0;
        int[][] res = new int[array.length][array[0].length];
        for(int i=0;i<array.length;i++){
            if(neUbivaet(array[i])){
                res[index]=array[i].clone();
                index++;
            }
        }
        for(int i=0;i<array.length;i++){
            if(!neUbivaet(array[i])){
                res[index]=array[i].clone();
                index++;
            }
        }
        return res;
    }

    public static int[][] readArrayFromFile(String fileName) throws FileNotFoundException {
        ArrayList<int[]> res = new ArrayList<>();
        Scanner scanner = new Scanner(new File(fileName));
        while (scanner.hasNextLine()) {
            String stroka = scanner.nextLine();
            String[] numbers = stroka.split(" ");
            int[] out = new int[numbers.length];
            for (int i = 0; i < numbers.length; i++) {
                out[i] = Integer.parseInt(numbers[i]);
            }
            res.add(out);
        }
        return res.toArray(new int[0][]);

    }
    public static void writeArrayToFile(String fileName, int[][] array) throws FileNotFoundException {
        PrintWriter out = new PrintWriter(fileName);

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                out.print(array[i][j]);
                out.print(" ");
            }
            out.println();
        }

        out.close();
    }

}
