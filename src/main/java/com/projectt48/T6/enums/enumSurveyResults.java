package com.projectt48.T6.enums;

/**
 * When the results of a survey can be seen, chosen by its author at its creation and never changed (HiF
 * APRES-TESTS.md §2). The author always sees them.
 */
public enum enumSurveyResults {
    /** Each member sees them once they have answered, and everyone once the survey is closed. */
    afterAnswer,
    /** Nobody but the author before the survey is closed; everyone after. */
    atClose,
    /** The author alone, always. */
    authorOnly
}
