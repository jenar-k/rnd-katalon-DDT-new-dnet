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

//TestObject Arealv1 = new TestObject()
//Arealv1.addProperty('xpath', ConditionType.EQUALS, ('//a[contains(text(), \'' + GlobalVariable.Arealv1) + '\')]')
//WebUI.click(Arealv1)
WebUI.click(findTestObject('null', 
        [('AreaLv1') : GlobalVariable.Arealv1]))

WebUI.click(findTestObject('null'))

Random rand = new Random()

int randomNumber2 = rand.nextInt(9000) + 1000

String randomText2 = 'KodA' + randomNumber2

GlobalVariable.KodeArea1 = randomText2

WebUI.setText(findTestObject('null'), 
    randomText2)

GlobalVariable.IndukArea1 = ('Area1' + (rand.nextInt(9000) + 1000))

println('Generated Area1: ' + GlobalVariable.IndukArea1)

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    GlobalVariable.IndukArea1)

//TestObject Arealv2 = new TestObject()
//Arealv2.addProperty('xpath', ConditionType.EQUALS, ('//a[contains(text(), \'' + GlobalVariable.Arealv2) + '\')]')
//WebUI.click(Arealv2)
WebUI.click(findTestObject('null', 
        [('AreaLv2') : GlobalVariable.Arealv2]))

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('null'), 
    FailureHandling.STOP_ON_FAILURE)

//TestObject IndukArea1 = new TestObject()
//IndukArea1.addProperty('xpath', ConditionType.EQUALS, ('//span[@class=\'k-list-item-text\' and text()=\'' + GlobalVariable.IndukArea1) + 
//    '\']')
//WebUI.click(IndukArea1)
WebUI.click(findTestObject('null', 
        [('IndukArea1') : GlobalVariable.IndukArea1]))

int randomNumber3 = rand.nextInt(9000) + 1000

String randomText3 = 'KodB' + randomNumber3

GlobalVariable.KodeArea2 = randomText3

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    randomText3)

GlobalVariable.IndukArea2 = ('Area2' + (rand.nextInt(900) + 100))

println('Generated Area2: ' + GlobalVariable.IndukArea2)

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    GlobalVariable.IndukArea2)

//TestObject Arealv3 = new TestObject()
//Arealv3.addProperty('xpath', ConditionType.EQUALS, ('//a[contains(text(), \'' + GlobalVariable.Arealv3) + '\')]')
//WebUI.click(Arealv3)
WebUI.click(findTestObject('null', 
        [('AreaLv3') : GlobalVariable.Arealv3]))

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('null'), 
    FailureHandling.STOP_ON_FAILURE)

//TestObject IndukArea2 = new TestObject()
//IndukArea2.addProperty('xpath', ConditionType.EQUALS, ('//span[@class=\'k-list-item-text\' and text()=\'' + GlobalVariable.IndukArea2) + 
//    '\']')
//WebUI.click(IndukArea2)
WebUI.click(findTestObject('null', 
        [('IndukArea2') : GlobalVariable.IndukArea2]))

int randomNumber5 = rand.nextInt(900) + 100

String randomText5 = 'KodC' + randomNumber5

GlobalVariable.KodeArea3 = randomText5

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    randomText5)

GlobalVariable.IndukArea3 = ('Area3' + (rand.nextInt(900) + 100))

println('Generated Area3: ' + GlobalVariable.IndukArea3)

WebUI.click(findTestObject('null'))

WebUI.setText(findTestObject('null'), 
    GlobalVariable.IndukArea3)

WebUI.click(findTestObject('null'))

WebUI.click(findTestObject('00.General/btn_save'))

WebUI.click(findTestObject('null'))

WebUI.verifyElementText(findTestObject('null'), 
    'Data Berhasil Disimpan!')

WebUI.click(findTestObject('null'))

