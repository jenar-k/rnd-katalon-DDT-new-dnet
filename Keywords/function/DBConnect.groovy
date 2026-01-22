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
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet
import java.sql.Statement

import internal.GlobalVariable

public class ConnectToDB {
	@Keyword
	def ConnectWithQuery(String setQuery) {

		String dbURL = "jdbc:sqlserver://${GlobalVariable.ipServer};databaseName=${GlobalVariable.dbName};encrypt=true;trustServerCertificate=true;"
		String username = GlobalVariable.dbUser
		String password = GlobalVariable.dbPassword

		Connection connection = null
		List<Map<String, Object>> resultList = []

		try {
			// Load SQL Server JDBC Driver
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver")

			// Connect to the database
			connection = DriverManager.getConnection(dbURL, username, password)
			WebUI.comment("Connected to the database successfully!")

			// Execute the query
			Statement statement = connection.createStatement()
			ResultSet resultSet = statement.executeQuery(setQuery)

			// Process the result set
			def metaData = resultSet.getMetaData()
			int columnCount = metaData.getColumnCount()

			while (resultSet.next()) {
				Map<String, Object> row = [:]
				for (int i = 1; i <= columnCount; i++) {
					row[metaData.getColumnName(i)] = resultSet.getObject(i)
				}
				resultList.add(row)
			}

			// Close resources
			resultSet.close()
			statement.close()
		} catch (Exception e) {
			e.printStackTrace()
		} finally {
			if (connection != null) {
				connection.close()
				WebUI.comment("Database connection closed.")
			}
		}
		return resultList
	}

	@Keyword
	def void executeQuery(String query) {

		String dbURL = "jdbc:sqlserver://${GlobalVariable.ipServer};databaseName=${GlobalVariable.dbName};encrypt=true;trustServerCertificate=true;"
		String username = GlobalVariable.dbUser
		String password = GlobalVariable.dbPassword
		Connection connection = null

		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver")
			connection = DriverManager.getConnection(dbURL, username, password)

			Statement statement = connection.createStatement()
			int rowsAffected = statement.executeUpdate(query)

			WebUI.comment("Rows affected: $rowsAffected")

			statement.close()
		} catch (Exception e) {
			e.printStackTrace()
		} finally {
			if (connection != null) {
				connection.close()
			}
		}
	}
}
