package utils;
public class ReadExcel
{
    public static void main(String[] args)
    {
        String filelocation = "D:/Excel-data";
        XSSFWorkbook wbook = new XSSFWorkbook(filelocation);
        XSSFSheet sheet = wbook.getSheetAt(0);
        XSSFrow row = sheet.getRow(1);
        XSSFCell cell = row.getCell(0);
        String value = cell.getStringCellValue();
        System.out.println(value);


    }
}