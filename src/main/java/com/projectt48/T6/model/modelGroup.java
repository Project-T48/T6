package com.projectt48.T6.model;


import com.projectt48.T6.enums.enumGroupContent;
import com.projectt48.T6.enums.enumTypeGroup;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;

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
     * The kinds of content the creator forbade at the creation of the group, never changed afterwards (HiF
     * APRES-TESTS.md §3); empty for a group that forbids nothing, and for every group made before. A name this
     * version does not know arrives as {@code null} and is ignored by {@link #getForbiddenContent()}.
     */
    private ArrayList<enumGroupContent> forbiddenContent = new ArrayList<>();

    /**
     * The city where the group was created (HiF CARTE.md §3.2), when its creator chose to give it and the reader may
     * see it (the type of the group decides); {@code null} otherwise. Only the search sends it.
     */
    private modelCity city;

    /**
     * Instantiates a new model group.
     */
    public modelGroup() {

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

    public modelExtraGroupUser getInfoUser() {
        return infoUser;
    }

    public void setInfoUser(modelExtraGroupUser infoUser) {
        this.infoUser = infoUser;
    }
}
