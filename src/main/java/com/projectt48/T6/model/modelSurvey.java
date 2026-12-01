package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumSurveyResults;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A survey (HiF APRES-TESTS.md §2): always anonymous, every answer final. Created in a group by a member whose circle
 * allows it or by the group's creator, or for the whole server by its administration ({@link #idGroup} empty).
 */
public class modelSurvey implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String idSurvey = "";
    /** The group it belongs to; empty for a survey of the administration, for the whole server. */
    private String idGroup = "";
    private String idAuthor = "";
    private String title = "";
    private ArrayList<modelSurveyQuestion> questions = new ArrayList<>();
    private enumSurveyResults results = enumSurveyResults.afterAnswer;
    /** Milliseconds since the epoch. */
    private long createdAt;
    /** When it closes by itself, chosen by the author within what their circle allows. */
    private long closesAt;
    /** When the author closed it before {@link #closesAt}; 0 while they have not. */
    private long closedAt;
    /** Survey of the administration: the circle levels it is for; empty for every member. */
    private ArrayList<Integer> circleLevels = new ArrayList<>();

    // ---- what the server says of it for the account that reads it
    /** This account has answered (the server keeps that apart from the answers, without any link). */
    private boolean answered;
    /** The number of answers so far. */
    private int answerCount;
    /** This account may see the results now. */
    private boolean resultsVisible;
    /** What answering costs this account: 0, answering is free (HiF 2.0.0-beta-19, APRES-TESTS.md §10). */
    private double answerCost;
    /**
     * The participants its creator paid for (1 point each, divided by the weight of the creator's circle): the survey
     * closes when they are all taken. 0 from a HiF older than 2.0.0-beta-19.
     */
    private int places;

    /**
     * The results as this reader may see them ({@link #isResultsVisible()}); {@code null} when they are not sent. Only
     * the export of groups fills it (HiF EXPORT.md §8); the chat asks for them by their own route.
     */
    private modelSurveyResults tally;

    public modelSurvey() {
    }

    /** Is it closed at this instant, by its date or by its author? */
    public boolean isClosed(long now) {
        return closedAt > 0 || now >= closesAt;
    }

    public String getIdSurvey() {
        return idSurvey;
    }

    public void setIdSurvey(String idSurvey) {
        this.idSurvey = idSurvey;
    }

    public String getIdGroup() {
        return idGroup == null ? "" : idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    public String getIdAuthor() {
        return idAuthor;
    }

    public void setIdAuthor(String idAuthor) {
        this.idAuthor = idAuthor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<modelSurveyQuestion> getQuestions() {
        return questions == null ? new ArrayList<>() : questions;
    }

    public void setQuestions(List<modelSurveyQuestion> questions) {
        this.questions = questions == null ? new ArrayList<>() : new ArrayList<>(questions);
    }

    public enumSurveyResults getResults() {
        return results == null ? enumSurveyResults.afterAnswer : results;
    }

    public void setResults(enumSurveyResults results) {
        this.results = results;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getClosesAt() {
        return closesAt;
    }

    public void setClosesAt(long closesAt) {
        this.closesAt = closesAt;
    }

    public long getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(long closedAt) {
        this.closedAt = closedAt;
    }

    public List<Integer> getCircleLevels() {
        return circleLevels == null ? new ArrayList<>() : circleLevels;
    }

    public void setCircleLevels(List<Integer> circleLevels) {
        this.circleLevels = circleLevels == null ? new ArrayList<>() : new ArrayList<>(circleLevels);
    }

    public boolean isAnswered() {
        return answered;
    }

    public void setAnswered(boolean answered) {
        this.answered = answered;
    }

    public int getPlaces() {
        return places;
    }

    public void setPlaces(int places) {
        this.places = places;
    }

    public int getAnswerCount() {
        return answerCount;
    }

    public void setAnswerCount(int answerCount) {
        this.answerCount = answerCount;
    }

    public boolean isResultsVisible() {
        return resultsVisible;
    }

    public void setResultsVisible(boolean resultsVisible) {
        this.resultsVisible = resultsVisible;
    }

    public double getAnswerCost() {
        return answerCost;
    }

    public void setAnswerCost(double answerCost) {
        this.answerCost = answerCost;
    }

    /** The results, or {@code null} when they were not sent (HiF EXPORT.md §8). */
    public modelSurveyResults getTally() {
        return tally;
    }

    public void setTally(modelSurveyResults tally) {
        this.tally = tally;
    }
}
