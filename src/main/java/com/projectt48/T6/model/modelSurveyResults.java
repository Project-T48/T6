package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The results of a survey, question by question, in the order of its questions (HiF APRES-TESTS.md §2). Nothing in
 * them tells who answered what.
 */
public class modelSurveyResults implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String idSurvey = "";
    private int answerCount;
    private ArrayList<Question> questions = new ArrayList<>();

    public modelSurveyResults() {
    }

    /** The results of one question; only the fields of its kind are filled. */
    public static class Question implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;

        /**
         * Single and multiple: how many chose each option. Scale: how many chose each value, from the lower bound up.
         */
        private ArrayList<Integer> counts = new ArrayList<>();
        /** Ranking: the mean rank of each option, 1 being first; lower is preferred. */
        private ArrayList<Double> meanRanks = new ArrayList<>();
        /** Text: the texts, in an order that says nothing of when they came. */
        private ArrayList<String> texts = new ArrayList<>();

        public Question() {
        }

        public List<Integer> getCounts() {
            return counts == null ? new ArrayList<>() : counts;
        }

        public void setCounts(List<Integer> counts) {
            this.counts = counts == null ? new ArrayList<>() : new ArrayList<>(counts);
        }

        public List<Double> getMeanRanks() {
            return meanRanks == null ? new ArrayList<>() : meanRanks;
        }

        public void setMeanRanks(List<Double> meanRanks) {
            this.meanRanks = meanRanks == null ? new ArrayList<>() : new ArrayList<>(meanRanks);
        }

        public List<String> getTexts() {
            return texts == null ? new ArrayList<>() : texts;
        }

        public void setTexts(List<String> texts) {
            this.texts = texts == null ? new ArrayList<>() : new ArrayList<>(texts);
        }
    }

    public String getIdSurvey() {
        return idSurvey;
    }

    public void setIdSurvey(String idSurvey) {
        this.idSurvey = idSurvey;
    }

    public int getAnswerCount() {
        return answerCount;
    }

    public void setAnswerCount(int answerCount) {
        this.answerCount = answerCount;
    }

    public List<Question> getQuestions() {
        return questions == null ? new ArrayList<>() : questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions == null ? new ArrayList<>() : new ArrayList<>(questions);
    }
}
