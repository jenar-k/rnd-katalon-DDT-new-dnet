import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable as GlobalVariable

import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.exception.BrowserNotOpenedException
import com.kms.katalon.core.configuration.RunConfiguration

class Check_Browser {
	//Save temporary the Login status
	private static boolean isLoginRunning = false
	
	/**
	 * Executes before every test case starts.
	 * @param testCaseContext related information of the executed test case.
	 */
	@BeforeTestCase
	def checkBrowserOpened(TestCaseContext testCaseContext) {
		
		String testCaseId = testCaseContext.getTestCaseId()
		String source = RunConfiguration.getExecutionSource()

		WebUI.comment(">>> [Listener] BeforeTestCase Triggered for: " + testCaseId)
		WebUI.comment("Execution Source: " + source)
		
		//unnecessary code
		//def source = RunConfiguration.getExecutionSource()
		//WebUI.comment("Execution Source: " + source)
		
		// --- Skip folder Common Test Case
		if (testCaseId.startsWith("Test Cases/Common Test Case/")) {
			WebUI.comment("Skipping browser check for test case inside Common Test Case")
			return
		}
		
		// --- Skip when test case contain call test case: Login 
		if (testCaseId.toLowerCase().contains("login page")) {
			WebUI.comment("Skipping login logic for Login Page test case.")
			return
		}
		
		// --- Skip when login process is running
		if (isLoginRunning) {
			WebUI.comment("Login process already in progress, skipping browser check.")
			return
		}
		
		// --- Only applied for running in Test Case level (Not Test Suite)
		if (!source.contains('Test Suites')) {
			try {
				// Access web driver
				DriverFactory.getWebDriver()
				WebUI.comment("Browser is already running.")
			} catch (BrowserNotOpenedException e) {
				// --- Set flag sementara
				isLoginRunning = true
				
				// Set Browser Folder file Downloaded
				String path = System.getProperty("user.dir");
				String DOWNLOAD_FOLDER_PATH = path + File. separator + "Data Files" + File. separator + "Downloads";
				Map prefs = [('download.default_directory'): DOWNLOAD_FOLDER_PATH];
				WebUI.comment(DOWNLOAD_FOLDER_PATH)
				RunConfiguration.setWebDriverPreferencesProperty("prefs",prefs)
				
				// --- Open Browser & Login
				WebUI.comment("Browser not open. Opening and logging in...")
				WebUI.callTestCase(findTestCase('Common Test Case/0 GENERAL/Login'), [
					('url') : GlobalVariable.url, 
					('username') : GlobalVariable.username, 
					('password') : GlobalVariable.password], FailureHandling.STOP_ON_FAILURE)
				
				// --- Reset flag
				isLoginRunning = false
			}
		} else {
            WebUI.comment("Skipping browser checking")
        }
	}

		@BeforeTestSuite
		def variableGeneratorforTS() {
			// Set Browser Folder file Downloaded
			WebUI.comment("Set Browser Folder file Downloaded before running Test Suites")
			String path = System.getProperty("user.dir");
			String DOWNLOAD_FOLDER_PATH = path + File. separator + "Data Files" + File. separator + "Downloads";
			Map prefs = [('download.default_directory'): DOWNLOAD_FOLDER_PATH];
			WebUI.comment(DOWNLOAD_FOLDER_PATH)
			RunConfiguration.setWebDriverPreferencesProperty("prefs",prefs)
		}
}