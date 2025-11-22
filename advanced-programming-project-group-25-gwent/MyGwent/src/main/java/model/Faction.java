package model;

import java.util.ArrayList;

public class Faction {
    public ArrayList<Card> leaders;
    public ArrayList<Card> troops;
    public static ArrayList<Faction> allfactions = new ArrayList<>();
    protected String factionName;
    public Faction (ArrayList<Card> leaders , ArrayList<Card> troops){
        this.leaders = leaders;
        this.troops = troops;
        allfactions.add(this);
    }
    public String getFactionName(){
        return factionName;
    }





    ///////////
    public static ArrayList<String> monsterUnits = new ArrayList<>();
    public static void setMonsterUnits() {
        monsterUnits.add("Draug");
        monsterUnits.add("Leshen");
        monsterUnits.add("Kayran");
        monsterUnits.add("Toad");
        monsterUnits.add("Archas Behemoth");
        monsterUnits.add("Crone:Weavess");
        monsterUnits.add("Crone:Whispess");
        monsterUnits.add("Earth Elemental");
        monsterUnits.add("Fiend");
        monsterUnits.add("Fire Elemental");
        monsterUnits.add("Forktail");
        monsterUnits.add("Grave Hag");
        monsterUnits.add("griffin");
        monsterUnits.add("Ice Giant");
        monsterUnits.add("Plague Maiden");
        monsterUnits.add("Vampire:Katakan");
        monsterUnits.add("Werewolf");
        monsterUnits.add("Arachas");
        monsterUnits.add("Vampire:Bruxa");
        monsterUnits.add("Vampire:Ekimmara");
        monsterUnits.add("Vampire:Fleder");
        monsterUnits.add("Vampire:Garkain");

    }

    ///////////
    public static ArrayList<String> skelligeUnits = new ArrayList<>();
    public static void setSkellige() {
        skelligeUnits.add("Berserker");
        skelligeUnits.add("Vidkaarl");
        skelligeUnits.add("Svanrige");
        skelligeUnits.add("Udalryk");
        skelligeUnits.add("Donar an Hinder");
        skelligeUnits.add("Clan An Craite");
        skelligeUnits.add("Madman Lugos");
        skelligeUnits.add("Cerys");
        skelligeUnits.add("Kambi");
        skelligeUnits.add("Birna Bran");
        skelligeUnits.add("Clan Drummond Shieldmaiden");
        skelligeUnits.add("Clan Dimun Pirate");
        skelligeUnits.add("Clan Brokvar Archer");
        skelligeUnits.add("Ermion");
        skelligeUnits.add("Hjalmar");
        skelligeUnits.add("Young Berserker");
        skelligeUnits.add("Young Vidkaarl");
        skelligeUnits.add("Light Longship");
        skelligeUnits.add("War Longship");
        skelligeUnits.add("Draig Bon-Dhu");
        skelligeUnits.add("Olaf");
    }

    ///////////
    public static ArrayList<String> nilfgaardUnits = new ArrayList<>();
    public static void setNilfgaard() {
        nilfgaardUnits.add("Impera Brigade Guard");
        nilfgaardUnits.add("Stefan Skellen");
        nilfgaardUnits.add("Young Emissary");
        nilfgaardUnits.add("Cahir Mawr Dyffryn aep Ceallach");
        nilfgaardUnits.add("Vattir de Rideaux");
        nilfgaardUnits.add("Menno Coehorn");
        nilfgaardUnits.add("Puttkammer");
        nilfgaardUnits.add("Black Infantry Archer");
        nilfgaardUnits.add("Tibor Eggebracht");
        nilfgaardUnits.add("Renuald aep Matsen");
        nilfgaardUnits.add("Fringilla Vigo");
        nilfgaardUnits.add("Rotten Mangonel");
        nilfgaardUnits.add("Zerrikanian Fire Scorpian");
        nilfgaardUnits.add("Siege Engineer");
        nilfgaardUnits.add("Morvran Voorhis");
        nilfgaardUnits.add("Cynthia");
        nilfgaardUnits.add("Etolian Auxiliary Archers");
        nilfgaardUnits.add("Menno Coehoorn");
        nilfgaardUnits.add("Morteisen");
        nilfgaardUnits.add("Nausicaa Cavalry Rider");
        nilfgaardUnits.add("Siege Technician");
        nilfgaardUnits.add("Sweers");
        nilfgaardUnits.add("Vanhemar");
        nilfgaardUnits.add("Vreemde");
    }

    ///////////
    public static ArrayList<String> northernRealmsUnits = new ArrayList<>();
    public static void setNorthern() {

        northernRealmsUnits.add("Ballista");
        northernRealmsUnits.add("Catapult");
        northernRealmsUnits.add("Dragon Hunter");
        northernRealmsUnits.add("Dun Banner Medic");
        northernRealmsUnits.add("Esterad Thyssen");
        northernRealmsUnits.add("John Natalis");
        northernRealmsUnits.add("Kaedweni Siege Expert");
        northernRealmsUnits.add("Phillippa Eilhart");
        northernRealmsUnits.add("Poor Fucking Infantry");
        northernRealmsUnits.add("Prince Stennis");
        northernRealmsUnits.add("Redanian Foot Soldier");
        northernRealmsUnits.add("Sabrina Glevissing");
        northernRealmsUnits.add("Siege Tower");
        northernRealmsUnits.add("Siegfried of Denesle");
        northernRealmsUnits.add("Sigismund Dijkstra");
        northernRealmsUnits.add("Sile de Tansarville");
        northernRealmsUnits.add("Thaler");
        northernRealmsUnits.add("Vernon Roche");
        northernRealmsUnits.add("Ves");
        northernRealmsUnits.add("Yarpen Zirgrin");
    }

    ///////////
    public static ArrayList<String> scoiataelUnits = new ArrayList<>();
    public static void setScoiatael() {
        scoiataelUnits.add("Elven Skirmisher");
        scoiataelUnits.add("Yaevinn");
        scoiataelUnits.add("Ciaran aep");
        scoiataelUnits.add("Ciaran aep");
        scoiataelUnits.add("Dennis Cranmer");
        scoiataelUnits.add("Dol Blathanna Scout");
        scoiataelUnits.add("Dol Blathanna Archer");
        scoiataelUnits.add("Dwarven Skirmisher");
        scoiataelUnits.add("Havekar Healer");
        scoiataelUnits.add("Havekar Smuggler");
        scoiataelUnits.add("Ida Emean aep");
        scoiataelUnits.add("Riordain");
        scoiataelUnits.add("Toruviel");
        scoiataelUnits.add("Virhedd Brigade Recruit");
        scoiataelUnits.add("Virhedd Brigade Veteran");
        scoiataelUnits.add("Milva");
        scoiataelUnits.add("Seasenthessis");
        scoiataelUnits.add("Schirru");
        scoiataelUnits.add("Eithne");
        scoiataelUnits.add("Isengrim Faoiltiarna");
    }

    ///////////

}
