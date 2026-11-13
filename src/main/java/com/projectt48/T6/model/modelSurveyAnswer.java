package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The answer to one question of a survey, at the same position as the question (HiF APRES-TESTS.md §2). Only the
 * field of the question's kind is read.
 */
public class modelSurveyAnswer implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Single: the one chosen option; multiple: the chosen options; ranking: every option, the preferred first. Options
     * are given by their position in the question.
     */
    private ArrayList<Integer> choices = new ArrayList<>();
    /** Scale: the chosen value. */
    private int value;
    /** Text: the free text. */
    private String text = "";

    public modelSurveyAnswer() {
    }

    public List<Integer> getChoices() {
        return choices == null ? new ArrayList<>() : choices;
    }

    public void setChoices(List<Integer> choices) {
        this.choices = choices == null ? new ArrayList<>() : new ArrayList<>(choices);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getText() {
        return text == null ? "" : text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
