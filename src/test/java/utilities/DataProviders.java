package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="DropdownDataProvider")
	public String [][] DropdownDataProvider()
	{
		System.out.println(System.getProperty("user.dir"));
		String filePath="C:\\TestingData\\MySheet.xlsx";
		ExcelUtility xutil=new ExcelUtility();	
		int ttlrows=ExcelUtility.getRowCount(filePath, "MySheet");
		int ttlcol=ExcelUtility.getColCount(filePath,  "MySheet");
		String data[][]=new String[ttlrows-1][ttlcol];
		for(int i=1;i<ttlrows;i++)
		{
			for(int j=0;j<ttlcol;j++)
			{
			data[i-1][j]=ExcelUtility.getCellvalue(filePath, "MySheet", i,j);
			}
		}
		return data;
	}

}
