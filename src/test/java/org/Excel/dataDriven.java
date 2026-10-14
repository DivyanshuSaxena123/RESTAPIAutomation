package org.Excel;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class dataDriven {
    public static void main(String[] args) throws IOException {


    }


    public ArrayList<String> getData(String testCaseName) throws IOException {
        ArrayList<String> list = new ArrayList<String>();
        FileInputStream fis = new FileInputStream(new File("/Users/punchh_divyanshu/Downloads/Book1.xlsx"));
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        int sheets = workbook.getNumberOfSheets();

        for (int i = 0; i<sheets; i++) {
            //XSSFSheet sheet = workbook.getSheetAt(i);
            if (workbook.getSheetName(i).trim().equalsIgnoreCase("Sheet1")) {
                XSSFSheet sheet1 = workbook.getSheetAt(i);

                Iterator<Row> rows = sheet1.iterator();
                Row firstRow = rows.next();
                Iterator<Cell> ce = firstRow.cellIterator();
                int k = 0;
                int coloumn = 0;
                while (ce.hasNext()) {
                    Cell cell = ce.next();
                    if (cell.getStringCellValue().equalsIgnoreCase("TestCase")) {
                        coloumn = k;
                    }
                    k++;

                }
                System.out.println(coloumn);

                //once row is identified then scan entire testcase column to identify purchase testcase row
                while (rows.hasNext()) {
                    Row r = rows.next();
                    if (r.getCell(coloumn).getStringCellValue().equalsIgnoreCase(testCaseName)) {
                        //after you grab purchase testcase row = pull all the data of that row and feed into test
                        Iterator<Cell> cv = r.cellIterator();
                        while (cv.hasNext()) {
                            //Now as real life scenario we dont what datatype data will be stored in excel.
                            Cell c = cv.next();
                            if(c.getCellType()==CellType.STRING){
                                list.add(c.getStringCellValue());
                            }
                            else if(c.getCellType()== CellType.NUMERIC){
                                list.add(NumberToTextConverter.toText(c.getNumericCellValue()));
                            }
                        }

                    }
                }
            }
        }
        return list;
    }
}


