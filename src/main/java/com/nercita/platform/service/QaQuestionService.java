package com.nercita.platform.service;


import com.nercita.platform.domain.QaQuestion;
import java.util.List;

public interface QaQuestionService {
    List<QaQuestion> selectQuestionList(QaQuestion question);
    QaQuestion selectQuestionById(Long questionId);
    int insertQuestion(QaQuestion question);
    int updateQuestion(QaQuestion question);
    int deleteQuestionById(Long questionId);
}
