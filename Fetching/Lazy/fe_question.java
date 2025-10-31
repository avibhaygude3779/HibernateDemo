package com.Fetching.Lazy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;
@Entity
public class fe_question {
    @Id
    @Column(name = "que_id")
    private int questionId;
    private String question;
    @OneToMany
    private List<fe_answer> ans;

    public fe_question() {
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<fe_answer> getAns() {
        return ans;
    }

    public void setAns(List<fe_answer> ans) {
        this.ans = ans;
    }

    @Override
    public String toString() {
        return "fe_question{" +
                "questionId=" + questionId +
                ", question='" + question + '\'' +
                ", ans=" + ans +
                '}';
    }
}
