package com.nercita.platform.mapper;

import com.nercita.platform.domain.QaQuestion;

import java.util.List;

public interface QaQuestionMapper {
    List<QaQuestion> selectQuestionList(QaQuestion question);
    QaQuestion selectQuestionById(Long questionId);
    int insertQuestion(QaQuestion question);
    int updateQuestion(QaQuestion question);
    int deleteQuestionById(Long questionId);
}