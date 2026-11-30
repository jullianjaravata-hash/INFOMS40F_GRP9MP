package com.example.javafx_test;

public class Ability {
    private int abilityCode;
    private int championCode;
    private String abilityName;
    private String keySlot;
    private String description;
    private float cd;

    public Ability(int abilityCode, int championCode, String abilityName, String keySlot, String description, float cd)
    {
        this.abilityCode = abilityCode;
        this.championCode = championCode;
        this.abilityName = abilityName;
        this.keySlot = keySlot;
        this.description = description;
        this.cd = cd;
    }

    public int getAbilityCode () { return abilityCode; }

    public int getChampionCode () { return championCode; }

    public String getAbilityName () { return abilityName; }

    public String getKeySlot () { return keySlot; }

    public String getDescription () { return description; }

    public float getCd () { return cd; }
}
