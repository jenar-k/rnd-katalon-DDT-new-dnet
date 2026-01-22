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
import com.kms.katalon.core.reporting.ReportUtil
import com.lowagie.text.*
import com.lowagie.text.pdf.*
import java.text.SimpleDateFormat
import java.util.Date
import java.io.File
import com.itextpdf.text.*
import com.itextpdf.text.pdf.*
import java.awt.Color
import java.util.List
import function.CustomScreenshot

class Custom_Report  {
    
static List<Map<String, String>> testCaseResults = []
static String testSuiteTitle = ""
static long startTime = 0
static long suiteStartTime = 0
static long suiteEndTime = 0

@BeforeTestCase
def beforeTestCase(TestCaseContext testCaseContext) {
	GlobalVariable.TestCaseName = testCaseContext.getTestCaseId().split('/').last()
	startTime = System.currentTimeMillis()
}

@BeforeTestSuite
def getTestSuiteTitle(TestSuiteContext testSuiteContext) {
	GlobalVariable.testSuiteTitle = testSuiteContext.getTestSuiteId().split('/').last()
	WebUI.comment("Test Suite yang sedang berjalan: " + testSuiteTitle)
	suiteStartTime = System.currentTimeMillis()
}

@AfterTestCase
def captureTestCaseResults(TestCaseContext testCaseContext) {
    String testCaseTitle = testCaseContext.getTestCaseId().split('/').last()
    String status = testCaseContext.getTestCaseStatus()
	
	long endTime = System.currentTimeMillis()
	long elapsedTime = (endTime - startTime) / 1000
	WebUI.comment("⏳ Elapsed Time: " + elapsedTime + " seconds")
	
	CustomScreenshot.saveScreenshot()

    if (status == 'FAILED') {
		
		WebUI.comment("❌ Screenshot ketika gagal disimpan di: " + GlobalVariable.screenshotPath)
		
    } else {
        WebUI.comment("✅ Screenshot ketika berhasil disimpan di: " + GlobalVariable.screenshotPath)
    }

	Thread.sleep(3000)
    File screenshotFile = new File(GlobalVariable.screenshotPath)
    if (!screenshotFile.exists()) {
        WebUI.comment("⚠️ Screenshot tidak ditemukan di: " + GlobalVariable.screenshotPath)
        GlobalVariable.screenshotPath = ""
    } else {
        WebUI.comment("📸 Screenshot ditemukan di: " + GlobalVariable.screenshotPath)
    }

    // Simpan hasil test case
    testCaseResults.add([
        "title"       : testCaseTitle,
        "status"      : status,
        "description" : "N/A",
		"elapsedTime" : elapsedTime + " sec",
        "screenshot"  : GlobalVariable.screenshotPath
    ])
}

@AfterTestSuite
def generateCustomPDF(TestSuiteContext testSuiteContext) {
    try {
		
		suiteEndTime = System.currentTimeMillis()
		long totalTime = (suiteEndTime - suiteStartTime) / 1000
		String formattedSuiteTime = formatDuration(totalTime)
		
        if (testCaseResults.isEmpty()) {
            WebUI.comment("⚠️ No test case results captured! Check captureTestCaseResults function.")
            return
        }

        String reportDir = "Reports/CustomPDF/"
        new File(reportDir).mkdirs()
        String timeStamp = new SimpleDateFormat("dd-MM-yyyy").format(new Date())
        String pdfFilePath = reportDir + timeStamp + " Report_" + testSuiteContext.getTestSuiteId().replace("/", "_") + ".pdf"

        Document document = new Document(PageSize.A4.rotate())
        PdfWriter.getInstance(document, new FileOutputStream(pdfFilePath))
        document.open()

        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD)
        Paragraph title = new Paragraph("Test Execution Report - " + testSuiteContext.getTestSuiteId(), titleFont)
        title.setAlignment(Element.ALIGN_CENTER)
        document.add(title)

        String formattedDate = new SimpleDateFormat("dd-MM-yyyy").format(new Date())
        String infoLine = "Date: ${formattedDate} | Total Duration: ${formattedSuiteTime}"

        Font dateFont = new Font(Font.HELVETICA, 12, Font.NORMAL)
        Paragraph date = new Paragraph(infoLine, dateFont)
        date.setAlignment(Element.ALIGN_CENTER)
        document.add(date)
		
		Font urlFont = new Font(Font.HELVETICA, 12, Font.ITALIC, Color.BLUE)
		Paragraph urlParagraph = new Paragraph("Test Environment URL: " + GlobalVariable.url, urlFont)
		urlParagraph.setAlignment(Element.ALIGN_CENTER)
		document.add(urlParagraph)
		
		document.add(new Paragraph("\n"))

		PdfPTable table = new PdfPTable(5)
		table.setWidthPercentage(100)
		table.setWidths([4, 30, 48, 8, 10] as float[])

		addTableHeader(table, "No.", "Test Case", "Screenshot", "Status", "Duration")

		int rowNum = 1

        testCaseResults.each { testCase ->
			PdfPCell noCell = new PdfPCell(new Phrase(rowNum.toString(), new Font(Font.HELVETICA, 10)))
			noCell.setHorizontalAlignment(Element.ALIGN_CENTER)
			noCell.setVerticalAlignment(Element.ALIGN_MIDDLE)
			table.addCell(noCell)
            
			PdfPCell titleCell = new PdfPCell(new Phrase(testCase["title"], new Font(Font.HELVETICA, 10)))
			titleCell.setNoWrap(false)
			titleCell.setHorizontalAlignment(Element.ALIGN_LEFT) 
			titleCell.setVerticalAlignment(Element.ALIGN_MIDDLE) 
			table.addCell(titleCell)
            
			if (testCase["screenshot"]) {
        try {
            		Image screenshot = Image.getInstance(testCase["screenshot"])
					screenshot.scaleToFit(100, 60) // Sesuaikan ukuran gambar dalam tabel
					PdfPCell imageCell = new PdfPCell(screenshot, true)
					imageCell.setHorizontalAlignment(Element.ALIGN_CENTER)
					imageCell.setVerticalAlignment(Element.ALIGN_MIDDLE)
					imageCell.setPadding(5)
					table.addCell(imageCell)
        		} catch (Exception e) {
            table.addCell("Screenshot not found")
			}
				} else {
					table.addCell("No Screenshot")
			}

            Font statusFont = new Font(Font.HELVETICA, 10, Font.BOLD, 
			testCase["status"] == "PASSED" ? new Color(0, 128, 0) : new Color(255, 0, 0))
			PdfPCell statusCell = new PdfPCell(new Phrase(testCase["status"], statusFont))
			statusCell.setHorizontalAlignment(Element.ALIGN_CENTER)
			statusCell.setVerticalAlignment(Element.ALIGN_MIDDLE) 
			table.addCell(statusCell)
			
			PdfPCell durationCell = new PdfPCell(new Phrase(testCase["elapsedTime"], new Font(Font.HELVETICA, 10)))
			durationCell.setHorizontalAlignment(Element.ALIGN_LEFT)
			durationCell.setVerticalAlignment(Element.ALIGN_MIDDLE)
			table.addCell(durationCell)
			
			rowNum++
        }

        document.add(table)

        document.close()
        WebUI.comment("✅ Custom PDF Report Generated: " + pdfFilePath)

    } catch (Exception e) {
        WebUI.comment("❌ Error generating PDF report: " + e.getMessage())
    }
}

private void addTableHeader(PdfPTable table, String... headers) {
    Font headerFont = new Font(Font.HELVETICA, 10, Font.BOLD)
    headers.each { header ->
        PdfPCell cell = new PdfPCell(new Phrase(header, headerFont))
        cell.setBackgroundColor(Color.LIGHT_GRAY)
        cell.setHorizontalAlignment(Element.ALIGN_CENTER)
        table.addCell(cell)
    }
}

private String formatDuration(long totalSeconds) {
	long minutes = totalSeconds / 60
	long seconds = totalSeconds % 60
	return "${minutes} minutes ${seconds} seconds"
}

}
