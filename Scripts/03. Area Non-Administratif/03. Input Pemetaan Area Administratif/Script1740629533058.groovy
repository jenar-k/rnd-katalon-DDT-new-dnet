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
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import java.util.Random as Random
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import org.openqa.selenium.WebElement as WebElement

WebUI.verifyElementText(findTestObject('null'), 
    'Pemetaan Area Administratif')

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    GlobalVariable.AreaPemetaanProvinsi)

WebUI.waitForElementClickable(findTestObject('05.Area Non-Administratif/Tab_Area NonAdministratif/Tab-PemetaanAreaAdministratif/Checklst-Area'), 
    10)

WebUI.click(findTestObject('05.Area Non-Administratif/Tab_Area NonAdministratif/Tab-PemetaanAreaAdministratif/Checklst-Area'))

WebUI.click(findTestObject('05.Area Non-Administratif/Tab_Area NonAdministratif/Tab-PemetaanAreaAdministratif/lst-subarea'), 
    FailureHandling.STOP_ON_FAILURE)

List<WebElement> elements1 = WebUiCommonHelper.findWebElements(new TestObject().addProperty('xpath', ConditionType.EQUALS, 
        '//li[@role=\'option\']'), 10)

int dynamicIndex1 = elements1.size()

WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, ('(//li[@role=\'option\'])[' + dynamicIndex1) + 
        ']'))

WebUI.scrollToPosition(0, 999999)

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'DKI JAKARTA')

WebUI.scrollToPosition(0, 0)

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    GlobalVariable.AreaPemetaanKota)

WebUI.waitForElementClickable(findTestObject('05.Area Non-Administratif/Tab_Area NonAdministratif/Tab-PemetaanAreaAdministratif/Checklst-AreaKota'), 
    10, FailureHandling.OPTIONAL)

WebUI.click(findTestObject('05.Area Non-Administratif/Tab_Area NonAdministratif/Tab-PemetaanAreaAdministratif/Checklst-AreaKota'))

WebUI.click(findTestObject('05.Area Non-Administratif/Tab_Area NonAdministratif/Tab-PemetaanAreaAdministratif/lst-subarea'), 
    FailureHandling.STOP_ON_FAILURE)

List<WebElement> elements2 = WebUiCommonHelper.findWebElements(new TestObject().addProperty('xpath', ConditionType.EQUALS, 
        '//li[@role=\'option\']'), 10)

int dynamicIndex2 = elements2.size()

WebUI.click(new TestObject().addProperty('xpath', ConditionType.EQUALS, ('(//li[@role=\'option\'])[' + dynamicIndex2) + 
        ']'))

WebUI.scrollToPosition(0, 999999)

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'YOGYAKARTA')

WebUI.scrollToPosition(0, 0)

WebUI.waitForElementClickable(findTestObject('null'), 
    10)

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('00.General/btn_save'))

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'Daftar Kota yang Belum Masuk dalam Pemetaan Area!')

