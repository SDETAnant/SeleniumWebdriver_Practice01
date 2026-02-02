package javaPractice;

public class RevWordinString {

	public static void main(String[] args) {

          String input="Automation Test engg";
          String words[]=input.split(" ");
          String result="";
          for(String word : words)
          {
        	   
        	  if(word.equals("Test"))
        	  {
        		  String rev="";
        		  for(int i=word.length()-1;i>=0;i--)
        		  {
        			  rev=rev+word.charAt(i);
        		  }
        		  result=result+rev+ " ";
        	  }
        	  System.out.println(result);
          }
		System.out.println(result);

	}

}
