package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    private int num;

    public A2 getA(int num)
    {  
        this.num=num;
        return this;
    }

    @Override
    public String foo(String str)
    {
       
        int new_len = str.length();
        int og_len =  new_len / (this.num + 1);
        return str.substring(0, og_len);


       
    }
	
}
