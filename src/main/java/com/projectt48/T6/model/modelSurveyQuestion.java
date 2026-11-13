package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumSurveyQuestionType;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/** One question of a survey (HiF APRES-TESTS.md §2). */
public class modelSurveyQuestion implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private enumSurveyQuestionType type = enumSurveyQuestionType.single;
    private String label = "";
    /** The options of a single, multiple or ranking question, in their order; empty for the others. */
    private ArrayList<String> options = new ArrayList<>();
    /** The bounds of a scale question, both included. */
    private int scaleMin = 1;
    private int scaleMax = 5;
    /**
     * The address of a media shown with the question (a resource path, as a message media), or empty. The author's
     * circle decides which kinds they may add, as for messages.
     */
    private String media = "";

    public modelSurveyQuestion() {
    }

    public enumSurveyQuestionType getType() {
        return type;
    }

    public void setType(enumSurveyQuestionType type) {
        this.type = type;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getOptions() {
        return options == null ? new ArrayList<>() : options;
    }

    public void setOptions(List<String> options) {
        this.options = options == null ? new ArrayList<>() : new ArrayList<>(options);
    }

    public int getScaleMin() {
        return scaleMin;
    }

    public void setScaleMin(int scaleMin) {
        this.scaleMin = scaleMin;
    }

    public int getScaleMax() {
        return scaleMax;
    }

    public void setScaleMax(int scaleMax) {
        this.scaleMax = scaleMax;
    }

    public String getMedia() {
        return media == null ? "" : media;
    }

    public void setMedia(String media) {
        this.media = media;
    }
}
