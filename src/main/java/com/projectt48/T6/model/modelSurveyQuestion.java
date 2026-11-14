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

    /** The id HiF gives the question when it stores it (its part, HiF 2.0.0-beta-18); empty in a survey being written. */
    private String id = "";
    /**
     * Its page, from 1: the first question is on page 1, each next one on the same page or the next. A HiF older than
     * 2.0.0-beta-18 ignores it (one page).
     */
    private int page = 1;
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

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPage() {
        return Math.max(1, page);
    }

    public void setPage(int page) {
        this.page = page;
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
