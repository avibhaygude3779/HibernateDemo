package com.map.OneToOne;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Answer {
    @Id
    private int ans_id;
    private String ans;

    public Answer() {
    }

    public Answer(int ans_id, String ans) {
        this.ans_id = ans_id;
        this.ans = ans;
    }

    public int getAns_id() {
        return ans_id;
    }

    public void setAns_id(int ans_id) {
        this.ans_id = ans_id;
    }

    public String getAns() {
        return ans;
    }

    public void setAns(String ans) {
        this.ans = ans;
    }
}
