package com.jrj.cms.utils;

public class Test {
    public static void main(String[] args){
        final String[] sql = {"crop_type like '%苹果%' or","suitable_planting_area like '%山东%' and",""};

        for(int i=0;i<sql.length;i++){
            sql[i] = sql[i].replaceAll("(\\s*(and|or))+$", "");
        }
        String whereClause = String.join(" and ", sql);
        whereClause = whereClause.replaceAll("(\\s*(and|or|))+$","");
        System.out.println(whereClause);

    }
}
