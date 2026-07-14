package Utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderClass {


		//DataProvider 1
		
		@DataProvider(name="LoginData")
		public String [][] getData() throws IOException{
			String path=".\\testData\\OpenCart_LoginData.xlsx"; //taking xl file from testdata
			
			ExcelUtilis xlUtil=new ExcelUtilis(path);  // creating an object
			int totalrow=xlUtil.getRowCount("sheet1");
			int totalcols=xlUtil.getCellCount("sheet1", 1);
			
			String loginData[][]=new String[totalrow][totalcols]; // create two [][]arrow to store data
			
			for(int i=1;i<=totalrow;i++) {
				for(int j=0;j<totalcols;j++) {   //i is row and j is col
					loginData[i-1][j]=xlUtil.getCellData("sheet1", i, j); 
				}
			}
			return loginData ;
		}
		
		//DataProvider 2 
		
		//DataProvider 3

	}


