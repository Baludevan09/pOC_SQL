import com.kms.katalon.core.configuration.RunConfiguration

import db.DatabaseUtils
import excel.ExcelUtils
import internal.GlobalVariable




String tableName = "user_data"

List<String> columns = ["username", "role_type", "employee_name", "status"]

Map<String, Object> filters = [role_type: "ESS"]

List<Map<String, Object>> result = DatabaseUtils.getDataa(tableName, columns, filters)

println(result)
String excelPath =
RunConfiguration.getProjectDir() +
"/Data Files/write.xlsx"

ExcelUtils.writeDataToSheet(excelPath,GlobalVariable.EXCEL_SHEET,result)
/*
	 * ist<Map<String, Object>> users = DatabaseUtils.getData("user_data",
	 * "employee_name", "username")
	 * 
	 * println(users)
	 * 
	 * 
	 * 
	 * 
	 * String query =
	 * "UPDATE user_data SET employee_name = ? WHERE employee_name = ?"
	 * 
	 * DatabaseUtils.updateEmployeeName(Old_name, New_name, query)
	 */
 
          
 
 
 
 
// ---------------- Delete Employee Information ----------------
	


/*
 * String query2 = "DELETE FROM user_data WHERE employee_name = ?"
 * DatabaseUtils.deleteEmployeeByName(New_name, query2)
 * 
 * 
 * 
 * 
 * 
 * 
 * String query3 = "SELECT * FROM user_data WHERE employee_name = ?" boolean
 * isDeleted = DatabaseUtils.verifyEmployeeDeleted(New_name,query3)
 * println(isDeleted)
 * 
 * 
 * 
 * 
 * 
 * DatabaseUtils.deleteAllDataFromTable("user_data")
 */
	  
// ---------------- CLOSE DB ----------------
//DatabaseUtils.closeConnection()


