/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author mahmoud
 */
public class Match {
    private String nomStade;
    private Map<String, Integer> resultat;
    private String equipesParticipants;
    private String typeMatch;
    private int nombreSpectateurs;
    private LocalDate dateMatch;

    public Match(String nomStade, Map<String, Integer> resultat, String equipesParticipants,
            String typeMatch, int nombreSpectateurs, LocalDate dateMatch) {
        setNomStade(nomStade);
        setResultat(resultat);
        setEquipesParticipants(equipesParticipants);
        setTypeMatch(typeMatch);
        setNombreSpectateurs(nombreSpectateurs);
        setDateMatch(dateMatch);
    }

    public String getNomStade() {
        return nomStade;
    }

    public void setNomStade(String nomStade) {
        this.nomStade = requireText(nomStade, "nomStade");
    }

    public String getEquipesParticipants() {
        return equipesParticipants;
    }

    public void setEquipesParticipants(String equipesParticipants) {
        this.equipesParticipants = requireText(equipesParticipants, "equipesParticipants");
    }

    public String getTypeMatch() {
        return typeMatch;
    }

    public void setTypeMatch(String typeMatch) {
        this.typeMatch = requireText(typeMatch, "typeMatch");
    }

    public int getNombreSpectateurs() {
        return nombreSpectateurs;
    }

    public void setNombreSpectateurs(int nombreSpectateurs) {
        if (nombreSpectateurs < 0) {
            throw new IllegalArgumentException("nombreSpectateurs must not be negative");
        }
        this.nombreSpectateurs = nombreSpectateurs;
    }

    public LocalDate getDateMatch() {
        return dateMatch;
    }

    public void setDateMatch(LocalDate dateMatch) {
        this.dateMatch = Objects.requireNonNull(dateMatch, "dateMatch");
    }

    public Map<String, Integer> getResultat() {
        return Collections.unmodifiableMap(resultat);
    }

    public void setResultat(Map<String, Integer> resultat) {
        Objects.requireNonNull(resultat, "resultat");
        if (resultat.size() != 2) {
            throw new IllegalArgumentException("A match must have exactly two teams");
        }
        Map<String, Integer> copy = new HashMap<>();
        resultat.forEach((team, goals) -> {
            String validTeam = requireText(team, "team name");
            Objects.requireNonNull(goals, "goals");
            if (goals < 0) {
                throw new IllegalArgumentException("Goals must not be negative");
            }
            copy.put(validTeam, goals);
        });
        this.resultat = copy;
    }

    private static String requireText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName);
        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value;
    }

    @Override
    public String toString() {
        return "Match{" + "nomStade=" + nomStade + ", resultat=" + resultat
                + ", equipesParticipants=" + equipesParticipants + ", typeMatch=" + typeMatch
                + ", nombreSpectateurs=" + nombreSpectateurs + ", dateMatch=" + dateMatch + '}';
    }
}

