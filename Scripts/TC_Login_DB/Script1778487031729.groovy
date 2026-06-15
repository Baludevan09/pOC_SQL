import java.sql.ResultSet

import com.kms.katalon.core.configuration.RunConfiguration

import db.DatabaseUtils
import db.QueryManager
import excel.ExcelManager
import excel.ExcelUtils
import internal.GlobalVariable
import orange_UI.OrangeUtils


String path = RunConfiguration.getProjectDir() + "/Data Files/QueryData.xlsx"

ExcelManager.openWorkbook(path, sheet1)

OrangeUtils orange = new OrangeUtils()

// GET QUERY
String loginQuery = QueryManager.getQuery(GetLogin)

// DB CALL
ResultSet rs = DatabaseUtils.executeQuery(loginQuery)

String username = ""
String password = ""

while (rs.next()) {
    username = rs.getString("username")
    password = rs.getString("password")
}

// UI
println("URL check: "+GlobalVariable.Orange_URL)
orange.openApplication(GlobalVariable.Orange_URL)
orange.takeScreenshot(screenshot1)
orange.login(username, password)
orange.takeScreenshot(screenshot2)
orange.navigateToAdminPage()
orange.takeScreenshot(screenshot3)

List<Map<String, String>> users =
orange.getUserTableData()

// ---------------- INSERT USERS INTO DB ----------------

for (Map<String, String> user : users) {

String username1 =
	orange.escapeSql(user.username)

String role =
	orange.escapeSql(user.role)

String employee =
	orange.escapeSql(user.employee)

String status =
	orange.escapeSql(user.status)

	String queryUpdate=QueryManager.getQuery(getupdateQuery)
	
	queryUpdate = 
	String.format(
			queryUpdate,
			username,
			role,
			employee,
			status
	)

	
	DatabaseUtils.executeUpdate(queryUpdate)
	
	List<Map<String, Object>> usersList =
	DatabaseUtils.getData(userData, "role_type")
	
	println(usersList)
	
	String excelPath =
	RunConfiguration.getProjectDir() +
	"/Data Files/write.xlsx"

ExcelUtils.writeDataToSheet(excelPath,GlobalVariable.EXCEL_SHEET,usersList)
}
// CLOSE
DatabaseUtils.closeConnection()
ExcelManager.closeWorkbook()
orange.closeBrowser()