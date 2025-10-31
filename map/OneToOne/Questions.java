package com.map.OneToOne;

import jakarta.persistence.*;

@Entity
public class Questions {
    @Id
    private int question_id;
    private String question;
    @OneToOne
    @JoinColumn(name = "a_id")
    private Answer ans;

   public Questions()
   {

   }
    public Questions(int question_id, String question, Answer ans) {
        this.question_id = question_id;
        this.question = question;
        this.ans = ans;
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

    public Answer getAns() {
        return ans;
    }

    public void setAns(Answer ans) {
        this.ans = ans;
    }
}
