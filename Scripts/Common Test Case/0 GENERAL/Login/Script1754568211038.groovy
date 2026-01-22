import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import java.awt.Toolkit
import com.kms.katalon.core.configuration.RunConfiguration

WebUI.openBrowser('')

assert url != null && url.trim() != '' : 'URL dari Test Data KOSONG'

WebUI.navigateToUrl(url)

String runWith = RunConfiguration.getExecutionProperties().toString()
WebUI.comment(runWith)
if (!runWith.contains('HEADLESS')) {
	WebUI.maximizeWindow()
}

WebUI.verifyElementText(findTestObject('01.Login/01.1 Login Page/Assert_New DNET'), 'New DNET')

WebUI.setText(findTestObject('01.Login/01.1 Login Page/TxtBox_Input username'), username)

WebUI.setText(findTestObject('01.Login/01.1 Login Page/TxtBox_Input password'), password)

WebUI.click(findTestObject('01.Login/01.1 Login Page/btn_Login'))
