package org.cloud.spring.model;

/**
 * Modèle pour les statistiques d'auteur
 */
public class AuthorStats {
    
    private String name;
    private int count;
    private double percentage;

    public AuthorStats(String name, int count, double percentage) {
        this.name = name;
        this.count = count;
        this.percentage = percentage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}