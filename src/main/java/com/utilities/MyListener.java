package com.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class MyListener extends BaseClass implements ITestListener{

	private static final Logger log = LogManager.getLogger(MyListener.class);
	@Override
	public void onTestStart(ITestResult result) {
		log.info("Test Case Execution Started "+result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		log.info("Test Case Pass "+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		log.info("Test Case Failed "+result.getName());
		TakesScreenshot tks = (TakesScreenshot) driver;
		File source = tks.getScreenshotAs(OutputType.FILE);
		File target= new File("C:\\Users\\JBK\\Desktop\\Batch270\\Hybrid_FrameWork\\target\\Screen.png");
		
		try {
			FileHandler.copy(source, target);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		log.info("Test Case Skipped"+result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		log.info("Test suite execution started ");
	}

	@Override
	public void onFinish(ITestContext context) {
		log.info("Test suite execution completed ");
	}

}
