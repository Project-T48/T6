/*
 *
 */
package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumStatusConnectionUser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

// TODO: Auto-generated Javadoc
public class modelUserWs implements Serializable {

    private static final long serialVersionUID = 1L;
    private ConcurrentHashMap<String, enumStatusConnectionUser> mapMachineStatus = new ConcurrentHashMap<>();

    private ConcurrentHashMap<String, ArrayList<String>> mapListGroupConnectedMachine = new ConcurrentHashMap<>();
    private String idUser = "";
    private String name = "";
    private String photoUser = "";
    private String signature = "";

    private int nbMessageDay = 0, nbMessageAll = 0;

    public int getNbMessageDay() {
        return nbMessageDay;
    }

    public void setNbMessageDay(int nbMessageDay) {
        this.nbMessageDay = nbMessageDay;
    }

    public int getNbMessageAll() {
        return nbMessageAll;
    }

    public void setNbMessageAll(int nbMessageAll) {
        this.nbMessageAll = nbMessageAll;
    }

    private ArrayList<modelCirclePurchase> modelCirclePurchases = new ArrayList<>();

    /** The circle the user holds, computed by HiF (POINTS-V2.md §1); empty when the server did not say. */
    private String idCircle = "";

    public String getIdCircle() {
        return idCircle;
    }

    public void setIdCircle(String idCircle) {
        this.idCircle = idCircle;
    }

    /**
     * How long the messages of this user stay displayed, in milliseconds, computed by HiF from the circle held and the
     * items bought; 0 when the server did not say.
     */
    private long timeDisplay = 0;

    public long getTimeDisplay() {
        return timeDisplay;
    }

    public void setTimeDisplay(long timeDisplay) {
        this.timeDisplay = timeDisplay;
    }

    public ArrayList<modelCirclePurchase> getModelCirclePurchases() {
        return modelCirclePurchases;
    }

    public void setModelCirclePurchases(ArrayList<modelCirclePurchase> modelCirclePurchases) {
        this.modelCirclePurchases = modelCirclePurchases;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public String getName() {
        return name;
    }

    public void setName(String nameUser) {
        this.name = nameUser;
    }

    public String getPhotoUser() {
        return photoUser;
    }

    public void setPhotoUser(String photoUser) {
        this.photoUser = photoUser;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public ConcurrentHashMap<String, enumStatusConnectionUser> getMapMachineStatus() {
        return mapMachineStatus;
    }

    public void setMapMachineStatus(ConcurrentHashMap<String, enumStatusConnectionUser> mapMachineStatus) {
        this.mapMachineStatus = mapMachineStatus;
    }

    public void setMapListGroupConnectedMachine(ConcurrentHashMap<String, ArrayList<String>> mapListGroupConnectedMachine) {
        this.mapListGroupConnectedMachine = mapListGroupConnectedMachine;
    }

    public void setMachineStatus(String machine, enumStatusConnectionUser status) {
        mapMachineStatus.put(machine, status);
        mapListGroupConnectedMachine.putIfAbsent(machine, new ArrayList<>());
    }
    public ConcurrentHashMap<String, ArrayList<String>> getMapListGroupConnectedMachine() {
        return mapListGroupConnectedMachine;
    }

    public void setListGroupConnectedMachine(String machine, ArrayList<String> listGroupConnected, boolean removeOldValue) {
        // une seule opération sur la table : un lecteur ne voit jamais la machine absente entre
        // le retrait de l'ancienne liste et la pose de la nouvelle
        mapListGroupConnectedMachine.compute(machine, (key, old) -> {
            final ArrayList<String> tempoList = new ArrayList<>();
            if (old != null && !removeOldValue) tempoList.addAll(old);
            tempoList.addAll(listGroupConnected);
            return tempoList;
        });
    }
}
