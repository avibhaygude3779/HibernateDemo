package com.Fetching.Lazy;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class fe_answer {
    @Id
    private int ansId;
    private String answer;

    public fe_answer() {
    }

    public int getAnsId() {
        return ansId;
    }

    public void setAnsId(int ansId) {
        this.ansId = ansId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "fe_answer{" +
                "ansId=" + ansId +
                ", answer='" + answer + '\'' +
                '}';
    }
}
