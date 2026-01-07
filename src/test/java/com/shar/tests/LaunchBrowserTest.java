package com.shar.tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowserTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String browserName = "Chrome";
        System.out.println("Running test on: " + browserName);

        String url="https://automationexercise.com";
        driver.get(url);

        System.out.println("Title is: " + driver.getTitle());
        String title = driver.getTitle();
        int titleLength = title.length();
        boolean isTitleEmpty = title.isEmpty();

        System.out.println("Title length: " + titleLength);
        System.out.println("Is title empty? " + isTitleEmpty);
        if (title.contains("Automation")) {
            System.out.println("Page loaded correctly");
        } else {
            System.out.println("Page NOT loaded correctly");
        }

        driver.quit();
    }
}
