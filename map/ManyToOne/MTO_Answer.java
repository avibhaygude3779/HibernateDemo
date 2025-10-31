package com.map.ManyToOne;

import jakarta.persistence.*;

@Entity
public class MTO_Answer {
    @Id
    @Column(name = "MTO_Ans_Id")
    private int ans_id;
    @Column(name = "MTO_Answer")
    private String answer;
    @ManyToOne
    @JoinColumn(name = "MTO_Que_Id")
    private MTO_Question question;

    public MTO_Answer() {
    }

    public int getAns_id() {
        return ans_id;
    }

    public void setAns_id(int ans_id) {
        this.ans_id = ans_id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public MTO_Question getQuestion() {
        return question;
    }

    public void setQuestion(MTO_Question question) {
        this.question = question;
    }

    @Override
    public String toString() {
        return "MTO_Answer{" +
                "ans_id=" + ans_id +
                ", answer='" + answer + '\'' +
                ", question=" + question +
                '}';
    }
}
