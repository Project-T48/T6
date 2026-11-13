package com.projectt48.T6.enums;

/**
 * The kinds of question a survey can ask (HiF APRES-TESTS.md §2).
 *
 * <ul>
 *   <li>{@link #single}: one option among several;</li>
 *   <li>{@link #multiple}: any number of options, at least one;</li>
 *   <li>{@link #scale}: one whole number between the question's bounds;</li>
 *   <li>{@link #text}: a free text;</li>
 *   <li>{@link #ranking}: every option, in the order of preference.</li>
 * </ul>
 */
public enum enumSurveyQuestionType {
    single,
    multiple,
    scale,
    text,
    ranking;

    /** Does this kind of question offer options to choose or to order? */
    public boolean hasOptions() {
        return this == single || this == multiple || this == ranking;
    }
}
