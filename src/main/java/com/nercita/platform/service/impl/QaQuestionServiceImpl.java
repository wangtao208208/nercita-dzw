package com.nercita.platform.service.impl;


import com.nercita.platform.domain.QaQuestion;
import com.nercita.platform.mapper.QaQuestionMapper;
import com.nercita.platform.service.QaQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QaQuestionServiceImpl implements QaQuestionService {

    @Autowired
    private QaQuestionMapper questionMapper;

    @Override
    public List<QaQuestion> selectQuestionList(QaQuestion question) {
        return questionMapper.selectQuestionList(question);
    }

    @Override
    public QaQuestion selectQuestionById(Long questionId) {
        return questionMapper.selectQuestionById(questionId);
    }

    @Override
    public int insertQuestion(QaQuestion question) {
        return questionMapper.insertQuestion(question);
    }

    @Override
    public int updateQuestion(QaQuestion question) {
        return questionMapper.updateQuestion(question);
    }

    @Override
    public int deleteQuestionById(Long questionId) {
        return questionMapper.deleteQuestionById(questionId);
    }
}
