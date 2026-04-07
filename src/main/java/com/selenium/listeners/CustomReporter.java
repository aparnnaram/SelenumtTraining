package com.selenium.listeners;

import org.testng.IReporter;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.xml.XmlSuite;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class CustomReporter implements IReporter {

    @Override
    public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {
        String reportPath = outputDirectory + File.separator + "CustomSummaryReport.html";

        int totalPassed = 0;
        int totalFailed = 0;
        int totalSkipped = 0;

        for (ISuite suite : suites) {
            Map<String, ISuiteResult> results = suite.getResults();

            for (ISuiteResult suiteResult : results.values()) {
                ITestContext context = suiteResult.getTestContext();
                totalPassed += context.getPassedTests().size();
                totalFailed += context.getFailedTests().size();
                totalSkipped += context.getSkippedTests().size();
            }
        }

        try (FileWriter writer = new FileWriter(reportPath)) {
            writer.write("<html><head><title>Custom Summary Report</title></head><body>");
            writer.write("<h1>Custom TestNG Summary Report</h1>");
            writer.write("<table border='1' cellpadding='8' cellspacing='0'>");
            writer.write("<tr><th>Passed</th><th>Failed</th><th>Skipped</th></tr>");
            writer.write("<tr>");
            writer.write("<td>" + totalPassed + "</td>");
            writer.write("<td>" + totalFailed + "</td>");
            writer.write("<td>" + totalSkipped + "</td>");
            writer.write("</tr>");
            writer.write("</table>");
            writer.write("</body></html>");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}