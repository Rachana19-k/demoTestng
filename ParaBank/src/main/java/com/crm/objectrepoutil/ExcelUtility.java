package com.crm.objectrepoutil;

import java.io.FileInputStream;

import java.io.FileOutputStream;


import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	
	public String readingDataFromExcel(String name, int row, int cell) throws Exception {
		FileInputStream fis1 = new FileInputStream("./testdata/TestDataPara.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		String data = wb.getSheet(name).getRow(row).getCell(cell).toString();
		return data;
	}

	public void writeDataBackFromExcel(String name,int row,int cell,String randInt) throws Exception  {
		
		FileInputStream fis = new FileInputStream("./testdata/TestDataPara.xlsx");
	
		Workbook wb1 = WorkbookFactory.create(fis);
		if( wb1.getSheet(name).getRow(row)==null)
				{
		wb1.getSheet(name).createRow(row);
		
		}
		wb1.getSheet(name).getRow(row).createCell(cell).setCellValue(randInt);
		FileOutputStream fos=new FileOutputStream("./testdata/TestDataPara.xlsx");
		wb1.write(fos);
		
	    wb1.close();
		
	
}

}