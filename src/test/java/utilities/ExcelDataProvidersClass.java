package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class ExcelDataProvidersClass {

	// Data provider 1
	@DataProvider(name = "LoginDetails")
	public Object[][] getLoginDetails() throws IOException {
		String filePath = "../AutomationFrameworkProject2/testData/OpenCartLoginTestData.xlsx";
		ExcelUtility xlUtil = new ExcelUtility(filePath);
		int numberOfRows = xlUtil.getRowCount("Sheet1");
		int numberOfCells = xlUtil.getCellCount("Sheet1", 1);
		// Create 2d array and will get data from Excel
		Object loginData[][] = new Object[numberOfRows][numberOfCells];
		for (int i = 1; i <= numberOfRows; i++) {
			for (int j = 0; j < numberOfCells; j++) {
				loginData[i - 1][j] = xlUtil.getCellData("Sheet1", i, j);
			}
		}
		return loginData;
	}

	// Data Provider 2

	// Data Provider 3
}
