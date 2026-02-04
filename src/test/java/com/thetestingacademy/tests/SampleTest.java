package com.thetestingacademy.tests;

import com.thetestingacademy.base.BaseTest;
import com.thetestingacademy.listeners.RetryAnalyzer;
import com.thetestingacademy.pageobjects.GoogleHomePage;
import com.thetestingacademy.utils.WebDriverManager;
import com.thetestingacademy.constants.Constants;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {
    private GoogleHomePage googleHomePage;

    @Test(description = "Test to verify Google Search functionality", retryAnalyzer = RetryAnalyzer.class)
    @Severity(SeverityLevel.CRITICAL)
    @Feature("Google Search")
    @Story("As a user, I want to search for a term using Google")
    @Description("Test Description: Verifies that the Google Search is working as expected")

    public void testGoogleSearch() {
        driver.get(Constants.BASE_URL);
        googleHomePage = new GoogleHomePage(driver);
        googleHomePage.searchFor("TheTestingAcademy");
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains("TheTestingAcademy"));
        Assert.assertTrue(driver.getTitle().contains("TheTestingAcademy"));
    }

    @DataProvider(name = "csvData")
    public Object[][] csvData() throws IOException {
        Path p = Paths.get("src/test/resources/testdata.csv");
        List<String> lines = Files.readAllLines(p, StandardCharsets.UTF_8);
        List<Object[]> rows = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) { // skip header
            String[] parts = lines.get(i).split(",", -1);
            String query = parts.length > 0 ? parts[0].trim() : "";
            String expected = parts.length > 1 ? parts[1].trim() : "";
            rows.add(new Object[]{query, expected});
        }
        return rows.toArray(new Object[0][]);
    }

    @Test(description = "Data-driven Google Search", dataProvider = "csvData", retryAnalyzer = RetryAnalyzer.class)
    public void testGoogleSearchDataDriven(String query, String expectedContains) {
        driver.get(Constants.BASE_URL);
        googleHomePage = new GoogleHomePage(driver);
        googleHomePage.searchFor(query);
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains(expectedContains));
        Assert.assertTrue(driver.getTitle().contains(expectedContains));
    }

    @Test(description = "Test to verify Google Search functionality2", retryAnalyzer = RetryAnalyzer.class)
    public void testGoogleSearchNegative() {
        driver.get(Constants.BASE_URL);
        googleHomePage = new GoogleHomePage(driver);
        googleHomePage.searchFor("TheTestingAcademy");
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.titleContains("TheTestingAcademy"));
        Assert.assertNotEquals(driver.getTitle(), "No Title");
    }
}
