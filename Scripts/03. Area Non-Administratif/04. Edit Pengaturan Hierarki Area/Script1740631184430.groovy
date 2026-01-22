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
    'Pengaturan Hierarki Area')

Random rand = new Random()

GlobalVariable.AreaPemetaanNew = ('AreaNew' + (rand.nextInt(9000) + 1000))

println('Generated AreaNew: ' + GlobalVariable.AreaPemetaanNew)

WebUI.setText(findTestObject('null'), 
    GlobalVariable.AreaPemetaanNew)

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('null'))

//TestObject AreaNew = new TestObject()
//AreaNew.addProperty('xpath', ConditionType.EQUALS, ('//h1[contains(text(), \'' + GlobalVariable.AreaPemetaanNew) + '\')]')
//WebUI.verifyElementText(AreaNew, GlobalVariable.AreaPemetaanNew)
WebUI.verifyElementText(findTestObject('null', 
        [('AreaPemetaanNew') : GlobalVariable.AreaPemetaanNew]), GlobalVariable.AreaPemetaanNew)

TestObject AreaNew = new TestObject()

AreaNew.addProperty('xpath', ConditionType.EQUALS, ('//h1[contains(text(), \'' + GlobalVariable.AreaPemetaanNew) + '\')]')

WebUI.verifyElementText(AreaNew, GlobalVariable.AreaPemetaanNew)

