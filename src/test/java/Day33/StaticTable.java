package Day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		int rows=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr")).size();
		System.out.println(rows);// for multiple tables
		
		//for single table
		//int row=driver.findElements(By.tagName("tr")).size();
	   // System.out.println(row);
	  
	    
	    //finding number of columns in table
	    
	    int colms=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//th")).size();//for multiple table
	    
	    //int colms=driver.findElements(By.tagName("th")).size();
        System.out.println(colms);	//single table
        
        //Read data from specific row and column 5th row and 1st column
        String bookname=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[5]//td[1]")).getText();
        
        //Read the data from all rows and columns
        for(int r=2;r<=rows;r++)
        {
        	for(int c=1;c<=colms;c++)
        	{
        		String value=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td["+c+"]")).getText();
        		System.out.println(value);
        	}
        	System.out.println();
        }
        //Print book name whose author is mukesh
        
        for(int r=2;r<=rows;r++)
        {
        	String authorname=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[2]")).getText();
        	if(authorname.equals("Mukesh"))
        	{
        		String bookName=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[2]//td[1]")).getText();
        		System.out.println(bookname+"\t"+authorname);
        	}
        	System.out.println();
        }
        
        //finding total price of books
        int total=0;
        for(int r=2;r<=rows;r++)
        {
        	String price=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td[4]")).getText();
        	total=total+Integer.parseInt(price);
        
        }
        System.out.println(total);
        driver.close();
	}

}
