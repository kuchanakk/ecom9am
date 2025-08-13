package pack1;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import commonMethods.ScreenShot;
import commonMethods.TestBase;
import objrep.Homepage;
import testData.Exceldata;

public class PopularItemsTest extends TestBase {
	
	static Homepage hp;
	static  Exceldata excel;
	static ScreenShot sch;
	
	@BeforeMethod
	public void openbrowser() {
		
		
		TestBase tb = new TestBase();
		tb.Browserinvoke("firefox");	
		
	}
	
	@AfterMethod
	public void closeb() {
		driver.close();
		
	}
	

	@Test
	public void tabtest() throws InterruptedException, IOException {
		Thread.sleep(10000);
		
		 hp = new Homepage(driver);
		 hp.popitemslink().click();
		 hp.tablink().click();
		 String  Actualtabtext=hp.producttext().getText();
		 
		  excel = new Exceldata();
		  String expectedTabtext=excel.readdata(1, 0);
		  
		  if(Actualtabtext.contains(expectedTabtext)) {
			  excel.writedata(1, 1, "valid data");
			  
		  }else {
			  
			  excel.writedata(1, 1, "invalid data"); 
			  Thread.sleep(5000);
			   sch= new ScreenShot();
			  sch.SShot();
			  
		  }
		
	}
	
	
	@Test
	public void laptoptest() throws InterruptedException, IOException {
		
		Thread.sleep(10000);
		 hp = new Homepage(driver);
		 hp.popitemslink().click();
		 hp.laplink().click();
		 String  Actuallaptext=hp.producttext().getText();
		 
		  excel = new Exceldata();
		  String expectedlaptext=excel.readdata(2, 0);
		  
		  if(Actuallaptext.contains(expectedlaptext)) {
			  excel.writedata(2, 1, "valid data");
			  
		  }else {
			  
			  excel.writedata(2, 1, "invalid data"); 
			  Thread.sleep(5000);
			   sch= new ScreenShot();
			  sch.SShot();
			  
		  }
		
	}
	
	@Test
	public void spktext() throws Exception {
		Thread.sleep(10000);
		 hp = new Homepage(driver);
		 hp.popitemslink().click();
		 hp.spklink().click();
		 String  Actualspktext=hp.producttext().getText();
		 
		  excel = new Exceldata();
		  String expectedspktext=excel.readdata(3, 0);
		  
		  if(Actualspktext.contains(expectedspktext)) {
			  excel.writedata(3, 1, "valid data");
			  
		  }else {
			  
			  excel.writedata(3, 1, "invalid data"); 
			  Thread.sleep(5000);
			   sch= new ScreenShot();
			  sch.SShot();
			  
		  }
		
		
	}
	
	
	
	
}
