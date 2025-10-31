package com.map.ManyToOne;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class MTO_Question {
    @Id
    @Column(name = "MTO_Que_Id")
    private int question_id;
    @Column(name = "MTO_Question")
    private String question;
    @OneToMany
    private List<MTO_Answer> ans;

    public MTO_Question() {
    }

    public int getQuestion_id() {
        return question_id;
    }

    public void setQuestion_id(int question_id) {
        this.question_id = question_id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<MTO_Answer> getAns() {
        return ans;
    }

    public void setAns(List<MTO_Answer> ans) {
        this.ans = ans;
    }

    @Override
    public String toString() {
        return "MTO_Question{" +
                "question_id=" + question_id +
                ", question='" + question + '\'' +
                ", ans=" + ans +
                '}';
    }
}
