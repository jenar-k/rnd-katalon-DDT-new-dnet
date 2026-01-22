package helpers

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFWorkbook


class ExcelHelper {

	// ------------------------------------------------------------
	// FOLDER UTILITIES
	// ------------------------------------------------------------

	/**
	 * Get automation download folder
	 */
	String getDownloadDir() {
		String base = System.getProperty("user.dir")
		return base + File.separator + "Data Files" + File.separator + "Downloads"
	}

	/**
	 * Clear download folder before a new download
	 */
	void clearDownloadFolder(String downloadDir) {
		File folder = new File(downloadDir)

		if (!folder.exists()) {
			folder.mkdirs()
			WebUI.comment("Download folder created: " + downloadDir)
			return
		}

		File[] files = folder.listFiles()
		if (files != null) {
			files.each { it.delete() }
		}

		WebUI.comment("Download folder cleared: " + downloadDir)
	}

	// ------------------------------------------------------------
	// DOWNLOAD HANDLING
	// ------------------------------------------------------------

	/**
	 * Wait for a finished Excel file (.xlsx)
	 */
	File waitForLatestFile(String dirPath, int timeoutSec = 30) {

		File folder = new File(dirPath)
		File latestFile = null

		while (timeoutSec > 0) {

			File[] files = folder.listFiles({ dir, name ->
				name.toLowerCase().endsWith(".xlsx") &&
						!name.startsWith('~$') &&
						!name.endsWith(".crdownload")
			} as FilenameFilter)

			if (files != null && files.length > 0) {
				files = files.sort { it.lastModified() }
				latestFile = files[-1]
				break
			}

			Thread.sleep(1000)
			timeoutSec--
		}

		if (latestFile == null) {
			throw new AssertionError("No Excel file downloaded in folder: ${dirPath}")
		}

		WebUI.comment("Downloaded excel file detected: ${latestFile.getName()}")
		return latestFile
	}

	/**
	 * Validate filename using regex pattern
	 */
	void verifyFilenamePattern(File file, String pattern) {

		if (file == null) {
			throw new AssertionError("File object is NULL")
		}

		String name = file.getName()

		if (!name.matches(pattern)) {
			throw new AssertionError(
			"Invalid filename format.\nExpected pattern: ${pattern}\nActual: ${name}"
			)
		}

		WebUI.comment("Filename pattern valid: ${name}")
	}

	/**
	 * Validate file exists & not empty
	 */
	void verifyFileNotEmpty(File file) {
		if (!file.exists()) {
			throw new AssertionError("File not found: ${file.getName()}")
		}
		if (file.length() == 0) {
			throw new AssertionError("File is empty: ${file.getName()}")
		}

		WebUI.comment("File exists and not empty")
	}

	// ------------------------------------------------------------
	// EXCEL OPERATIONS
	// ------------------------------------------------------------

	/**
	 * Open workbook
	 */
	Workbook openWorkbook(File file) {
		FileInputStream fis = new FileInputStream(file)
		return new XSSFWorkbook(fis)
	}

	/**
	 * Get sheet by name
	 */
	Sheet getSheet(Workbook wb, String sheetName) {
		Sheet sheet = wb.getSheet(sheetName)
		if (sheet == null) {
			throw new AssertionError("Sheet '${sheetName}' not found in workbook")
		}
		WebUI.comment("Sheet found: ${sheetName}")
		return sheet
	}

	/**
	 * Read a cell value directly
	 */
	String readCell(Sheet sheet, int rowIndex, int colIndex) {
		Row row = sheet.getRow(rowIndex)
		if (row == null) return null

		Cell cell = row.getCell(colIndex)
		if (cell == null) return null

		return cell.toString().trim()
	}

	/**
	 * Read a cell by column header name
	 */
	String readCellByColumn(Sheet sheet, int rowIndex, String columnName) {

		Row header = sheet.getRow(0)
		if (header == null) {
			throw new AssertionError("No header row in sheet")
		}

		int columnIndex = -1
		for (int i = 0; i < header.getLastCellNum(); i++) {
			if (header.getCell(i)?.toString()?.trim()?.equalsIgnoreCase(columnName)) {
				columnIndex = i
				break
			}
		}

		if (columnIndex == -1) {
			throw new AssertionError("Column '${columnName}' not found in Excel header")
		}

		return readCell(sheet, rowIndex, columnIndex)
	}

	// ------------------------------------------------------------
	// HEADER VERIFICATION
	// ------------------------------------------------------------

	/**
	 * Verify header must match EXACT order
	 */	
	boolean verifyHeaderExactFlexible(Sheet sheet, List<String> expectedHeader) {

		Row headerRow = sheet.getRow(0)
		if (headerRow == null) {
			KeywordUtil.markFailed("Header row not found")
			return false
		}

		List<String> actualHeader = []

		for (int i = 0; i < expectedHeader.size(); i++) {
			String cellValue = headerRow.getCell(i)?.toString()?.trim() ?: ""
			actualHeader.add(cellValue)
		}

		// Normalization helper closure
		def normalize = { String txt ->
			return txt
					?.replace('&amp;', '&')
					?.replace('&AMP;', '&')
					?.trim()
					?.toLowerCase()
		}

		for (int i = 0; i < expectedHeader.size(); i++) {

			String expectedNorm = normalize(expectedHeader[i])
			String actualNorm   = normalize(actualHeader[i])

			if (expectedNorm != actualNorm) {
				WebUI.comment("Header mismatch at col ${i+1}")
				WebUI.comment("Expected: ${expectedHeader[i]}")
				WebUI.comment("Actual  : ${actualHeader[i]}")
				return false
			}
		}

		WebUI.comment("Header match: ${expectedHeader}")
		return true
	}


	/**
	 * Verify header supports multi-language
	 */
	void verifyHeaderMultiLanguage(Sheet sheet, List<List<String>> allHeaders) {

		for (List<String> headerVariant : allHeaders) {
			try {
				if (verifyHeaderExactFlexible(sheet, headerVariant)) {
					WebUI.comment("Header matched variant: ${headerVariant}")
					return
				}
			}
			catch (Throwable ignored) {
				// lanjut cek bahasa lain
			}
		}

		KeywordUtil.markFailed("No header matched ANY language variant!")
	}


	// ------------------------------------------------------------
	// ROW VALIDATION
	// ------------------------------------------------------------

	/**
	 * Verify sheet has minimum 1 data row
	 */
	void verifyHasData(Sheet sheet) {
		int lastRow = sheet.getLastRowNum()
		if (lastRow <= 0) {
			throw new AssertionError("Sheet contains no data rows")
		}

		WebUI.comment("Sheet contains data. Total rows: ${lastRow}")
	}
}
