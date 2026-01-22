package function

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.configuration.RunConfiguration
import org.openqa.selenium.WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory

import internal.GlobalVariable

class CustomScreenshot {

	@Keyword
	def static saveScreenshot() {
		String testCaseName = GlobalVariable.TestCaseName

		String reportFolder = RunConfiguration.getReportFolder()
		String screenshotFolder = "${reportFolder}/Screenshots"
		new File(screenshotFolder).mkdirs()

		// Path file screenshot
		GlobalVariable.screenshotPath = "${screenshotFolder}/${testCaseName}.png"

		File screenshotFile = new File(GlobalVariable.screenshotPath)

		// Ambil Screenshot dan simpan jika belum ada
		if (screenshotFile.exists()) {
			WebUI.comment("Screenshot Sudah ada di: ${screenshotFile.absolutePath} — Lewati ambil Screenshoot")
			return
		}

		WebUI.takeScreenshot(GlobalVariable.screenshotPath,FailureHandling.OPTIONAL)

		//		Robot robot = new Robot()
		//		Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize())
		//		BufferedImage screenFullImage = robot.createScreenCapture(screenRect)
		//		ImageIO.write(screenFullImage, "png", new File(screenshotPath))

		WebUI.comment("✅ Screenshot disimpan di: " + GlobalVariable.screenshotPath)
	}
}
