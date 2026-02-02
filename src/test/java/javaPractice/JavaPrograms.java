package javaPractice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class JavaPrograms {

	
		
		// even and odd
	/*	int num[]= {1,2,4,4,12,14,16,19};
		int even=0;
		int odd=0;
		for(int i=0;i<num.length;i++)
		{
			if(num[i]%2==0)
			{
				System.out.print(i+" ");
			}
			
		}}
     */   // @Test(priority=1)
         void findDupliactes()
         {
    	 
          int num2[]= {1,2,5,3,2,22,2,2,2,5};
             Map<Integer, Integer> map=new HashMap<Integer, Integer>();
             for(int c:num2)
            	    // Step 4: Loop through each character in the array
                 {
                     // Step 5: If character already exists in the map, increase the count
                     if (map.containsKey(c)) 
                     {
                         map.put(c, map.get(c) + 1);
                     } 
                     // Step 6: If character is not in the map, add it with count 1
                     else 
                    {
                         map.put(c, 1);


                   }

                 }   

             // Step 2: Print elements which occur only once
             System.out.println("Non-duplicate elements:");
             for (Map.Entry<Integer, Integer> entry : map.entrySet())
             {
            	 if(entry.getValue()==99)
            	 {
            		 System.out.println(entry.getValue()+"  ");
            	 }
             }   }   
         
            public static void main(String[] args)
            {
            	/*Scanner sc = new Scanner(System.in);

                // Step 1: Read array size
                System.out.print("Enter number of elements in array: ");
                int size = sc.nextInt();

                int[] num = new int[size];

                // Step 2: Read array elements
                System.out.println("Enter array elements:");
                for (int i = 0; i < size; i++) {
                    num[i] = sc.nextInt();
                }

                // Step 3: Read expected range
                System.out.print("Enter the range (n): ");
                int n = sc.nextInt();

                boolean missingFound = false;

                System.out.print("Missing numbers are: ");

                // Step 4: Find missing numbers
                for (int i = 1; i <= n; i++) {

                    boolean found = false;

                    for (int j = 0; j < num.length; j++) {
                        if (num[j] == i) {
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.print(i + " ");
                        missingFound = true;
                    }
                }

                // Step 5: Final check
                if (!missingFound) {
                    System.out.println("No missing numbers found");
                }

                sc.close();
                
                */
            	int num[]= {1,2,3,56,2,3,34,45};
            	HashMap<Integer, Integer> map=new HashMap<>();
            	for(int n : num)
            	{
            		if(map.containsKey(n))
            		{
            			map.put(n, map.get(n)+1);
            		}
            		else
            		{
            			map.put(n,1);
            		}
            	}
            	for(Map.Entry<Integer, Integer> entry : map.entrySet())
            	{
            		if(entry.getValue()==1)
            		{
            			System.out.print(entry.getKey()+ " ");
            		}
            	}
            	
            }
         
         
}            
             
             
           


	


