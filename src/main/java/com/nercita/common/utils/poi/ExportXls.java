package com.nercita.common.utils.poi;

import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.ss.usermodel.HorizontalAlignment;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class ExportXls {

    public static void exclStringOut(String[] title, List<Object[]> list, OutputStream output) throws Exception {
        HSSFWorkbook wb = new HSSFWorkbook();
        if (list == null) {
            list = new ArrayList<>();
        }
        HSSFSheet sheet = wb.createSheet("用户自定义导出信息");
        HSSFFont headfont = wb.createFont();
        headfont.setFontName("宋体");
        headfont.setFontHeightInPoints((short) 11);// 字体大小
        HSSFCellStyle headstyle = wb.createCellStyle();
        headstyle.setFont(headfont);
        headstyle.setAlignment(HorizontalAlignment.CENTER);// 左右居中
        headstyle.setLocked(true);

        //  sheet.setDefaultRowHeight((short)460);//设置行高
        //sheet.setDefaultColumnWidth(4000);
        HSSFCellStyle setBorder = wb.createCellStyle();
	/*	setBorder.setBorderBottom(HSSFCellStyle.BORDER_THIN); //下边框  
		setBorder.setBorderLeft(HSSFCellStyle.BORDER_THIN);//左边框  
		setBorder.setBorderTop(HSSFCellStyle.BORDER_THIN);//上边框  
		setBorder.setBorderRight(HSSFCellStyle.BORDER_THIN);//右边框 
*/
        setBorder.setAlignment(HorizontalAlignment.CENTER);// 左右居中
        setBorder.setWrapText(true);//自动换行
        HSSFFont font2 = wb.createFont();
        font2.setFontHeightInPoints((short) 11);
        setBorder.setFont(font2);//选择需要用到的字体格式
        // 设置列宽  （第几列，宽度）
       /* sheet.setColumnWidth( 0, 3200);
        sheet.setColumnWidth( 1, 2400);
        sheet.setColumnWidth( 2, 5600);
        sheet.setColumnWidth( 3, 3400);
        sheet.setColumnWidth( 4, 3400);
        sheet.setColumnWidth( 5, 3400);
        sheet.setColumnWidth( 6, 4400);
        sheet.setColumnWidth(7, 4400);
        sheet.setColumnWidth( 8, 4400);
        sheet.setColumnWidth( 9, 4400);
        sheet.setColumnWidth( 10, 4400);
        sheet.setColumnWidth( 11, 6000);
        sheet.setColumnWidth( 12, 6000);
        sheet.setColumnWidth( 13, 6000);*/

        int rownum = 0;//行数

        HSSFRow row = sheet.createRow((int) rownum);

        for (int i = 0; i < title.length; i++) {
            HSSFCell cell = row.createCell(i);
            cell.setCellValue(title[i]);
            cell.setCellStyle(setBorder);
            cell.setCellStyle(headstyle);
            String str = title[i];
            if (str != null && !"".equals(str)) {
                if ("邮箱".equals(str)) {
                    sheet.setColumnWidth(i, 5000);
                } else {
                    int numberW = title[i].getBytes().length * 2 * 256;
                    if (numberW > 3000) {
                        sheet.setColumnWidth(i, title[i].getBytes().length * 2 * 256);
                    } else {
                        sheet.setColumnWidth(i, 3500);
                    }

                }

            } else {
                sheet.setColumnWidth(i, 2000);
            }


        }

        for (int i = 0; i < list.size(); i++) {
            Object[] obj = (Object[]) list.get(i);
            rownum++;
            row = sheet.createRow((int) rownum);
            for (int j = 0; j < obj.length; j++) {
                HSSFCell cell = row.createCell(j);
                cell.setCellValue(String.valueOf(obj[j] == null ? 0 : obj[j]));
                cell.setCellStyle(setBorder);
            }
        }
        try {
            output.flush();
            wb.write(output);
            output.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
