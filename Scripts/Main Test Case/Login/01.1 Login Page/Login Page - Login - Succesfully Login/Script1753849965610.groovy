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
import java.text.SimpleDateFormat as SimpleDateFormat

WebUI.comment('Open browser and navigate to login page')

WebUI.callTestCase(findTestCase('Common Test Case/0 GENERAL/Login'), [('url') : url, ('username') : username, ('password') : password], 
    FailureHandling.STOP_ON_FAILURE)

// Check User in System Configuration Dashboard
boolean isDashboardSC = WebUI.verifyElementPresent(findTestObject('01.Login/01.1 Login Page/Assert_Banner Title'), 3, FailureHandling.OPTIONAL)

// Check User in CRM, Product Dashbaord
boolean isDashboardCRMPrd = WebUI.verifyElementPresent(findTestObject('01.Login/01.1 Login Page/Assert_BannerCRMProduct', 
        [('welcometext') : 'Welcome to Dealer Network System !']), 3, FailureHandling.OPTIONAL)

// Check User in Purhasing, Finance, Customer Survey Dashboard
boolean isDashboardPrcFncCusSurvey = WebUI.verifyElementPresent(findTestObject('01.Login/01.1 Login Page/Assert_BannerPrurchasingFinanceCustomerSurvey', 
        [('welcometext') : 'Welcome!']), 3, FailureHandling.OPTIONAL)

WebUI.comment('Verify Dashboard')

switch (expectedDashboard) {
    case 'DashboardSC':
        assert isDashboardSC

        WebUI.comment('System Configuration Dashboard')

        break
    case 'DashboardCRMPrd':
        assert isDashboardCRMPrd

        WebUI.comment('CRM/Product Dashboard')

        break
    case 'DashboardPrcFncCusSurvey':
        assert isDashboardPrcFncCusSurvey

        WebUI.comment('Purchasing/Finance/Customer Survey Dashboard')

        break
    default:
        WebUI.takeScreenshot()

        KeywordUtil.markFailed('Unknown Dashboard Type')}

WebUI.comment('Verify language')

WebUI.verifyElementPresent(findTestObject('01.Login/01.1 Login Page/txt_language', [('lang') : 'EN']), 30)

WebUI.verifyElementText(findTestObject('01.Login/01.1 Login Page/txt_language', [('lang') : 'EN']), 'EN')

String timeStamp = new SimpleDateFormat('yyyyMMdd_HHmmss').format(new Date())

String fileName = "Login_${expectedDashboard}_${username}_${timeStamp}.png"

WebUI.comment('Take Screenshoot')

WebUI.takeScreenshot("Screenshots/$fileName")

WebUI.comment('Close Browser')

WebUI.closeBrowser()

