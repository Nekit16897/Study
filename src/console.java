import java.io.FileNotFoundException;
import java.util.List;

public class console {
    public static class InputArgs{
        String inputFile,outputFile,n;
    }
    public static void main(String[] args) throws FileNotFoundException {
        String inputFile = parseCmdArgs(args).inputFile;
        String outputFile = parseCmdArgs(args).outputFile;
        String n = parseCmdArgs(args).n;
        List<Integer> input = task.readFromFile(inputFile);
        List<Integer> result = task.createNewList(input,Integer.parseInt(n));
        task.writeToFile(result,outputFile);

    }
    public static InputArgs parseCmdArgs(String[] args){
        InputArgs res=new InputArgs();
        if(args.length<=1) System.exit(1);
        res.inputFile=args[0];
        res.outputFile=args[1];
        res.n=args[2];
        return res;


    }


}
