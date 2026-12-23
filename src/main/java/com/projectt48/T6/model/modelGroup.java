package com.projectt48.T6.model;


import com.projectt48.T6.enums.enumGroupContent;
import com.projectt48.T6.enums.enumTypeGroup;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;

public class modelGroup implements Serializable {

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = 1L;

    /**
     * The date.
     */
    protected Long date = 0L;

    private String idUser = "", descriptif = "", background = "", idGroup = "", name = "";
    private modelExtraGroupMessage infoMessage = new modelExtraGroupMessage();
    private modelExtraGroupUser infoUser = new modelExtraGroupUser();
    private enumTypeGroup typeGroup = enumTypeGroup.Public;

    /**
     * The tag group.
     */
    private ArrayList<String> tags = new ArrayList<>();
    /**
     * The nb user.
     */
    private boolean reported = false;

    /**
     * The group is read only for everyone: its creator entered the Underground (HiF UNDERGROUND.md §6.4, HiF
     * 2.0.0-beta-150). Never a personal space nor a conversation; false from an older HiF.
     */
    private boolean frozen = false;

    /**
     * The kinds of content the creator forbade at the creation of the group, never changed afterwards (HiF
     * APRES-TESTS.md §3); empty for a group that forbids nothing, and for every group made before. A name this
     * version does not know arrives as {@code null} and is ignored by {@link #getForbiddenContent()}.
     */
    private ArrayList<enumGroupContent> forbiddenContent = new ArrayList<>();

    /**
     * The city where the group was created (HiF CARTE.md §3.2), when its creator chose to give it and the reader may
     * see it (the type of the group decides); {@code null} otherwise. Only the search and the export of groups send it.
     */
    private modelCity city;

    /**
     * The surveys of the group (HiF APRES-TESTS.md §1 and §2) as the reader may see them, the newest first;
     * {@code null} when they are not sent. Only the export of groups fills it (HiF EXPORT.md §8, owner 2026-11-30:
     * the model holds every structure of a group); the chat reads them by their own route.
     */
    private ArrayList<modelSurvey> surveys;

    /**
     * The events of the group (HiF CARTE.md §4) as the reader may see them, the coming ones first; {@code null} when
     * they are not sent. Only the export of groups fills it (HiF EXPORT.md §8); the chat reads them by their own route.
     */
    private ArrayList<modelGroupEvent> events;

    /**
     * A conversation between two accounts (HiF CONVERSATIONS.md, owner 2026-12-08): a {@code Private} group locked to
     * these two accounts, its creator (who opened it) first. {@code null} for every ordinary group, and from a HiF
     * that does not know conversations: an older client sees an ordinary private group.
     */
    private ArrayList<String> conversation;

    /**
     * The owner of a personal space (HiF SUIVIS-ESPACES.md, owner 2026-12-12): a {@code Private} group, one per account,
     * whose accepted members read and write. {@code null} for every other group, and from a HiF that does not know
     * spaces: an older client sees an ordinary private group.
     */
    private String spaceOf;

    /**
     * In a conversation one account of which is in the 13th circle, may that one write (HiF UNDERGROUND.md §6.4, HiF
     * 2.0.0-beta-151)? {@code null} for every other group, and from an older HiF.
     */
    private com.projectt48.T6.enums.enumConversationWriting conversationWriting;

    /**
     * Instantiates a new model group.
     */
    public modelGroup() {

    }

    /** May the account of the conversation that is in the 13th circle write? {@code null} when neither is there. */
    public com.projectt48.T6.enums.enumConversationWriting getConversationWriting() {
        return conversationWriting;
    }

    public void setConversationWriting(com.projectt48.T6.enums.enumConversationWriting conversationWriting) {
        this.conversationWriting = conversationWriting;
    }

    public String getName() {
        return name;
    }

    /** The city where the group was created, or {@code null} (HiF CARTE.md §3.2). */
    public modelCity getCity() {
        return city;
    }

    public void setCity(modelCity city) {
        this.city = city;
    }

    /** The surveys of the group, or {@code null} when they were not sent (HiF EXPORT.md §8). */
    public List<modelSurvey> getSurveys() {
        return surveys;
    }

    /** Sets a copy of the surveys; {@code null} means not sent. */
    public void setSurveys(Collection<modelSurvey> surveys) {
        this.surveys = surveys == null ? null : new ArrayList<>(surveys);
    }

    /** The events of the group, or {@code null} when they were not sent (HiF EXPORT.md §8). */
    public List<modelGroupEvent> getEvents() {
        return events;
    }

    /** Sets a copy of the events; {@code null} means not sent. */
    public void setEvents(Collection<modelGroupEvent> events) {
        this.events = events == null ? null : new ArrayList<>(events);
    }

    /**
     * Sets the name.
     *
     * @param nameGroup the new name
     */
    public void setName(String nameGroup) {
        this.name = nameGroup;
    }

    /**
     * Gets the background.
     *
     * @return the background
     */
    public String getBackground() {
        return this.background;
    }

    /**
     * Sets the background.
     *
     * @param Background the new background
     */
    public void setBackground(String Background) {
        this.background = Background;
    }

    /**
     * Gets the id user.
     *
     * @return the id user
     */
    public String getIdUser() {
        return this.idUser;
    }

    /**
     * Sets the id user.
     *
     * @param userId the new id user
     */
    public void setIdUser(String userId) {
        this.idUser = userId;
    }

    /**
     * Gets the id group.
     *
     * @return the id group
     */
    public String getIdGroup() {
        return this.idGroup;
    }

    /**
     * Sets the id group.
     *
     * @param id_group the new id group
     */
    public void setIdGroup(String id_group) {
        this.idGroup = id_group;
    }

    /**
     * Gets the descriptif.
     *
     * @return the descriptif
     */
    public String getDescriptif() {
        return this.descriptif;
    }

    /**
     * Sets the descriptif.
     *
     * @param descriptif the new descriptif
     */
    public void setDescriptif(String descriptif) {
        this.descriptif = descriptif;
    }

    /**
     * Gets the date.
     *
     * @return the date
     */
    public Long getDate() {
        return date;
    }

    /**
     * Sets the date.
     *
     * @param date the new date
     */
    public void setDate(Long date) {
        this.date = date;
    }

    /**
     * Gets the tag group.
     *
     * @return the tag group
     */
    public ArrayList<String> getTags() {
        return tags;
    }

    /**
     * Sets the tag group.
     *
     * @param tagGroup the new tag group
     */
    public void setTags(ArrayList<String> tagGroup) {
        this.tags = tagGroup;
    }

    /** Is the group read only for everyone, its creator having entered the Underground (HiF UNDERGROUND.md §6.4)? */
    public boolean isFrozen() {
        return frozen;
    }

    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
    }

    public boolean isReported() {
        return reported;
    }

    public void setReported(boolean reported) {
        this.reported = reported;
    }

    /** The kinds of content forbidden in the group, in the order of {@link enumGroupContent}; a copy. */
    public EnumSet<enumGroupContent> getForbiddenContent() {
        return enumGroupContent.sorted(forbiddenContent);
    }

    public void setForbiddenContent(Collection<enumGroupContent> forbiddenContent) {
        this.forbiddenContent = new ArrayList<>(enumGroupContent.sorted(forbiddenContent));
    }

    /** May this kind of content be posted in the group, as far as the group says (the circle rights aside)? */
    public boolean allows(enumGroupContent kind) {
        return kind == null || !getForbiddenContent().contains(kind);
    }

    public enumTypeGroup getTypeGroup() {
        return typeGroup;
    }

    public void setTypeGroup(enumTypeGroup typeGroup) {
        this.typeGroup = typeGroup;
    }

    public modelExtraGroupMessage getInfoMessage() {
        return infoMessage;
    }

    public void setInfoMessage(modelExtraGroupMessage infoMessage) {
        this.infoMessage = infoMessage;
    }

    /** Is this group a conversation between two accounts (HiF CONVERSATIONS.md)? */
    public boolean isConversation() {
        return conversation != null && conversation.size() == 2;
    }

    /** The two accounts of a conversation, the one who opened it first; empty for an ordinary group. */
    public List<String> getConversation() {
        return isConversation() ? List.copyOf(conversation) : List.of();
    }

    /** Makes the group a conversation between these two accounts, or an ordinary group when {@code null}. */
    public void setConversation(String idOpener, String idOther) {
        this.conversation = idOpener == null || idOther == null ? null : new ArrayList<>(List.of(idOpener, idOther));
    }

    /**
     * The other account of a conversation, seen by {@code idViewer}; {@code null} for an ordinary group or for an
     * account that is not one of the two.
     */
    public String conversationPartner(String idViewer) {
        if (!isConversation() || idViewer == null) return null;
        if (idViewer.equals(conversation.get(0))) return conversation.get(1);
        if (idViewer.equals(conversation.get(1))) return conversation.get(0);
        return null;
    }

    /** Is this group a personal space (HiF SUIVIS-ESPACES.md)? */
    public boolean isSpace() {
        return spaceOf != null && !spaceOf.isEmpty();
    }

    /** The owner of a personal space; {@code null} for any other group. */
    public String getSpaceOf() {
        return isSpace() ? spaceOf : null;
    }

    /** Makes the group the personal space of this account, or an ordinary group when {@code null}. */
    public void setSpaceOf(String idOwner) {
        this.spaceOf = idOwner == null || idOwner.isEmpty() ? null : idOwner;
    }

    public modelExtraGroupUser getInfoUser() {
        return infoUser;
    }

    public void setInfoUser(modelExtraGroupUser infoUser) {
        this.infoUser = infoUser;
    }
}
