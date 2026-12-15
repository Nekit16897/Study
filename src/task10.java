import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class task10
{
    static void main() throws FileNotFoundException {
        List<int[]> arr = readarrayfromfile();
        arr = solution(arr);
        for(int i=0;i<arr.size();i++){
            for(int g=0;g<arr.get(i).length;g++){
                System.out.print(arr.get(i)[g]+" ");
            }
            System.out.println();
        }
    }
    public static List<int[]> solution(List<int[]> arr){
        arr.sort((a,b)->a[0]-b[0]);
        List<int[]> res = new ArrayList<>();
        int otrezok1=arr.get(0)[0];
        int otrezok2=arr.get(0)[1];
        for(int i=0;i< arr.size();i++){
            if(arr.get(i)[0]<=otrezok2){
                otrezok2 = Math.max(otrezok2,arr.get(i)[1]);
                if(i== arr.size()-1){
                    res.add(new int[]{otrezok1,otrezok2});
                }
            }
            else if(arr.get(i)[0]>otrezok2){

                res.add(new int[]{otrezok1,otrezok2});
                otrezok1=arr.get(i)[0];
                otrezok2=arr.get(i)[1];
                if(i== arr.size()-1){
                    res.add(new int[]{otrezok1,otrezok2});
                }
            }
        }

        return res;
    }
    public static List<int[]> readarrayfromfile() throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("input.txt"));
        List<int[]> res = new ArrayList<>();
        while(scanner.hasNextLine()){
            String[] test =scanner.nextLine().split(" ");
            int[] stroka = new int[2];
            for(int i=0;i< test.length;i++){
                stroka[i] = Integer.parseInt(test[i]);
            }
            res.add(stroka);
        }

        return res;
    }
}
