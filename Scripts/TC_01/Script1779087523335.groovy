import java.sql.ResultSet

import db.DatabaseUtils
import internal.GlobalVariable
import orange_UI.Orange_Utils

// ---------------- OBJECT CREATION ----------------

Orange_Utils orange = new Orange_Utils()

// ---------------- CONNECT DB ----------------

DatabaseUtils.connectDB()

// ---------------- FETCH LOGIN DATA ----------------

ResultSet rs =
        DatabaseUtils.executeQuery(
                "SELECT * FROM login_data WHERE id=1")

String username = ""
String password = ""

while (rs.next()) {

    username = rs.getString("username")

    password = rs.getString("password")
}

// ---------------- OPEN APPLICATION ----------------

orange.openApplication(GlobalVariable.Orange_URL)
orange.captureStep("TS01_Application_Launch")

// ---------------- LOGIN ----------------

orange.login(username, password)
orange.captureStep("TS02_OrangeHRM_MainPage")

// ---------------- VERIFY TITLE ----------------

String actualTitle = orange.getPageTitle()
assert actualTitle == OrangeHrmTitle

// ---------------- UPDATE TITLE IN DB ----------------

DatabaseUtils.executeUpdate(
        "UPDATE login_data SET title='${actualTitle}' WHERE id=1")

// ---------------- NAVIGATE ADMIN PAGE ----------------

orange.navigateToAdminPage()
orange.captureStep("TS03_AdminModule")

// ---------------- GET USER DATA ----------------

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

    String query =
            "INSERT INTO user_data " + "(username, role_type, employee_name, status) " + "VALUES " + "('${username1}', '${role}', '${employee}', '${status}')"

    DatabaseUtils.executeUpdate(query)

    println(
            "Inserted => " +
            "${username1} | ${role} | ${employee} | ${status}")
}
orange.captureStep("TS04_Final")
// ---------------- CLEANUP ----------------

DatabaseUtils.closeConnection()

orange.closeBrowser()