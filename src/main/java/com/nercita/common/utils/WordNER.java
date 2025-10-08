package com.nercita.common.utils;

import com.hankcs.hanlp.HanLP;
import com.hankcs.hanlp.mining.word.WordInfo;
import com.hankcs.hanlp.seg.common.Term;

import java.util.HashMap;
import java.util.List;

public class WordNER {

    public static void main(String[] args) {
        String text = "张三在酒泉凯地农业科技开发有限公司研究春季黄瓜和猪。";
        segment(text);
    }

    public static HashMap<String, String> segment(String text) {
        HashMap<String,String> wordMap = new HashMap<>();

        // 在程序启动时加载
        //CustomDictionary.add("北京大学", "nt 1000");
        // 分词 + 命名实体识别
        List<Term> termList = HanLP.segment(text);
        for (Term term : termList) {
            wordMap.put(term.word,term.nature.toString());
            System.out.println(term.word + " / " + term.nature.toString());
        }
        return wordMap;

    }
}
