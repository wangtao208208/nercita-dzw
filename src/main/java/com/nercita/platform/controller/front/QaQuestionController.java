package com.nercita.platform.controller.front;

import com.nercita.common.utils.WordNER;
import com.nercita.framework.web.controller.BaseController;
import com.nercita.framework.web.domain.AjaxResult;
import com.nercita.framework.web.page.TableDataInfo;
import com.nercita.platform.domain.CropVarieties;
import com.nercita.platform.domain.QaQuestion;
import com.nercita.platform.mapper.CropVarietiesMapper;
import com.nercita.platform.service.QaQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Controller
@RequestMapping("/question")
public class QaQuestionController extends BaseController {

    //private String prefix = "system/question";
    private String prefix = "front/varietys";

    @Autowired
    private QaQuestionService questionService;

    @Autowired
    private CropVarietiesMapper cropService;

    @GetMapping()
    public String question() {
        return prefix + "/askanswer";
    }

    @PostMapping("/answer")
    @ResponseBody
    public AjaxResult answer(@RequestBody QaQuestion qaQuestion) {
        try {
            final String[] sql = {"","",""};
            HashMap wordMap = WordNER.segment(qaQuestion.getContent());
            wordMap.forEach((word,nature)->{
                switch (nature.toString()){
                    case "nba":
                    case "nbp":
                        sql[0] += "crop_type like '%"+word.toString()+"%' or ";
                        break;
                    case "ns":
                    case "t":
                        sql[1] += "suitable_planting_area like '%"+word.toString()+"%' and ";
                        break;
                    case "nr":
                        sql[2] += "breeder like '%"+word.toString()+"%' and ";
                        break;
                    default:
                }
            });
            for (int i = 0; i < sql.length; i++) {
                if (sql[i].length() > 0) {
                    // 去掉末尾的 and 或 or（可重复）
                    sql[i] = sql[i].replaceAll("(\\s*(and|or|))+$", "");
                }
            }
            String whereClause = String.join(" and ", sql);
            whereClause = whereClause.replaceAll("(\\s*(and|or|))+$","");
            List<CropVarieties> cropList = cropService.selectByCondition(whereClause);

            if(!cropList.isEmpty()){
                CropVarieties crop = (CropVarieties) cropList.get(0);
                AjaxResult result = new AjaxResult();
                result.put("characteristics",crop.getCharacteristics());
                result.put("cultivationTechniques",crop.getCultivationTechniques());
                result.put("suitablePlantingArea",crop.getSuitablePlantingArea());
                result.put("precautions",crop.getPrecautions());
                result.put("code",0);
                result.put("msg",0);
                qaQuestion.setUserId("1");
                qaQuestion.setCropVarietyId(Long.valueOf(crop.getId()));
                qaQuestion.setStatus("0");//未回答
                qaQuestion.setAnswerTime(new Date());
                int rows = questionService.insertQuestion(qaQuestion);
                if(rows==1){
                    result.put("id",qaQuestion.getId());
                    return result;
                }
                return error("写入数据失败");
            }
            else{
                return error("未找到答案");
            }
        } catch (Exception e) {
            return error("生成答案失败：" + e.getMessage());
        }
    }


    @PostMapping("/answer_llm")
    @ResponseBody
    public AjaxResult answer_llm(@RequestBody QaQuestion qaQuestion) {
        try {
            AjaxResult result = new AjaxResult();
            return result;
        } catch (Exception e) {
            return error("生成答案失败：" + e.getMessage());
        }
    }


    @PostMapping("/feedback")
    @ResponseBody
    public AjaxResult feedback(@RequestBody QaQuestion qaQuestion) {
        try {
            questionService.updateQuestion(qaQuestion);
            AjaxResult result = new AjaxResult();
            result.put("code",0);
            result.put("msg","感谢您的反馈!");
            return result;
        } catch (Exception e) {
            return error("生成答案失败：" + e.getMessage());
        }

    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(QaQuestion question) {
        startPage();
        //List<QaQuestion> list = questionService.selectQuestionList(question);
        List<QaQuestion> list = new ArrayList<>();
        QaQuestion qaQuestion = new QaQuestion();
        qaQuestion.setAnswerContent("answer: hello world");
        list.add(qaQuestion);
        return getDataTable(list);
    }



    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(QaQuestion question) {
        question.setUserId(question.getUserId());
        return toAjax(questionService.insertQuestion(question));
    }

    @GetMapping("/answer/{questionId}")
    public String answer(@PathVariable("questionId") Long questionId, ModelMap mmap) {
        mmap.put("question", questionService.selectQuestionById(questionId));
        return prefix + "/answer";
    }

    @GetMapping("/detail/{questionId}")
    public String detail(@PathVariable("questionId") Long questionId, ModelMap mmap) {
        mmap.put("question", questionService.selectQuestionById(questionId));
        return prefix + "/detail";
    }
}