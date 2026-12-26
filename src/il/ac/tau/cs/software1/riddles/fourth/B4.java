package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;



public class B4 implements Iterator<String>{
    private int counter;
    private int k;
    private String[] strings;

    public B4(String[] strings, int k)
    {
        this.strings=strings;
        this.k=k;
    }


    public boolean hasNext()
    {
        return counter < k * strings.length;
    }

    public String next()
    {

        String result =  strings[counter % strings.length];
        counter +=1;
        return result;

    }
	
}
