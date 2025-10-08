package com.jrj.cms.utils;

import com.hankcs.hanlp.HanLP;
import com.hankcs.hanlp.dictionary.CustomDictionary;
import com.hankcs.hanlp.seg.common.Term;

import java.util.List;

public class NERExample {
    public static void main(String[] args) {
        String text = "张三在酒泉凯地农业科技开发有限公司研究春季黄瓜和猪。";
        // 在程序启动时加载
        //CustomDictionary.add("北京大学", "nt 1000");
        //CustomDictionary.add("玉米", "n 1000");
        // 分词 + 命名实体识别
        List<Term> termList = HanLP.segment(text);

        for (Term term : termList) {
            System.out.println(term.word + " / " + term.nature);
        }
    }
}