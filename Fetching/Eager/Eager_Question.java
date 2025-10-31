package com.Fetching.Eager;

import com.Fetching.Lazy.fe_answer;
import jakarta.persistence.*;

import java.util.List;
@Entity
public class Eager_Question {
    @Id
    @Column(name = "que_id")
    private int questionId;
    private String question;
    @OneToMany(mappedBy = "answer", fetch = FetchType.LAZY)
    private List<Eager_Answers> ans;

    public Eager_Question() {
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

    public List<Eager_Answers> getAns() {
        return ans;
    }

    public void setAns(List<Eager_Answers> ans) {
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
