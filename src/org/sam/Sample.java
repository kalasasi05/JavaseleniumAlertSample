package org.sam;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sample {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/FileUpload.html");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='SwitchTo']")).click();
		
		driver.findElement(By.xpath("//a[text()='Alerts']")).click();
		
		driver.findElement(By.xpath("(//a[@data-toggle='tab'])[1]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
		driver.switchTo().alert().accept();

		WebElement Text = driver.findElement(By.xpath("//button[@onclick='alertbox()']"));
		
		String text2 = Text.getText();
		System.out.println(text2);
		
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
		
		driver.findElement(By.xpath("//button[text()='click the button to display a confirm box ']")).click();
		driver.switchTo().alert().dismiss();
		WebElement Dis = driver.findElement(By.xpath("//p[contains(text(),'You Pressed')]"));
		String DisT = Dis.getText();
		System.out.println(DisT);
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
		driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
		driver.switchTo().alert().sendKeys("Jaysasi");
		driver.switchTo().alert().accept();
		WebElement Prompt = driver.findElement(By.xpath("//p[@id='demo1']"));
		@Nullable
		String attribute = Prompt.getText();
		System.out.println(attribute);
		
		
		for(int i=0;i<=100;i++)
			
		{
			System.out.println(attribute);
			
		}
		
		@Nullable
		
		String title = driver.getTitle();
		System.out.println(title);
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		
		
		
	
		
	}

}
