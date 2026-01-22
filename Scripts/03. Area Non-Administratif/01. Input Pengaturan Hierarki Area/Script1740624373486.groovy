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

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'Daftar Area Non-Administratif')

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'Pengaturan Hierarki Area')

Random rand = new Random()

int randomNumber1 = rand.nextInt(9000) + 1000

String randomText1 = 'Testing New Dnet' + randomNumber1

WebUI.setText(findTestObject('null'), 
    randomText1)

WebUI.selectOptionByIndex(findTestObject('null'), 
    3)

GlobalVariable.Arealv1 = ('Arealva' + (rand.nextInt(9000) + 1000))

GlobalVariable.Arealv2 = ('Arealvb' + (rand.nextInt(9000) + 1000))

GlobalVariable.Arealv3 = ('Arealvc' + (rand.nextInt(9000) + 1000))

println('Generated Arealva: ' + GlobalVariable.Arealv1)

println('Generated Arealvb: ' + GlobalVariable.Arealv2)

println('Generated Arealvc: ' + GlobalVariable.Arealv3)

WebUI.setText(findTestObject('null'), 
    GlobalVariable.Arealv1)

WebUI.setText(findTestObject('null'), 
    GlobalVariable.Arealv2)

WebUI.setText(findTestObject('null'), 
    GlobalVariable.Arealv3)

WebUI.scrollToPosition(0, 0)

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'Konfigurasi Struktur Area')
