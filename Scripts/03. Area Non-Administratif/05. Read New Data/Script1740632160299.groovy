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
import java.util.Random as Random
import com.kms.katalon.core.testobject.ConditionType as ConditionType

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'Daftar Area Non-Administratif')

//TestObject AreaPemetaanNew = new TestObject()
//AreaPemetaanNew.addProperty('xpath', ConditionType.EQUALS, ('//a[contains(text(), \'' + GlobalVariable.AreaPemetaanNew) + 
//    '\')]')
WebUI.setText(findTestObject('null'), GlobalVariable.AreaPemetaanNew)

//WebUI.verifyElementText(AreaPemetaanNew, GlobalVariable.AreaPemetaanNew)
WebUI.verifyElementText(findTestObject('null', [('AreaPemetaanNew1') : GlobalVariable.AreaPemetaanNew]), 
    GlobalVariable.AreaPemetaanNew)

TestObject AreaPemetaanNew = new TestObject()

AreaPemetaanNew.addProperty('xpath', ConditionType.EQUALS, ('//a[contains(text(), \'' + GlobalVariable.AreaPemetaanNew) + 
    '\')]')

WebUI.setText(findTestObject('null'), GlobalVariable.AreaPemetaanNew)

WebUI.verifyElementText(AreaPemetaanNew, GlobalVariable.AreaPemetaanNew)

WebUI.verifyElementText(findTestObject('null'), 
    'DKI JAKARTA, YOGYAKARTA')

