package bg.sofia.uni.fmi.mjt.show;

import bg.sofia.uni.fmi.mjt.show.date.DateEvent;
import bg.sofia.uni.fmi.mjt.show.elimination.EliminationRule;
import bg.sofia.uni.fmi.mjt.show.elimination.LowestRatingEliminationRule;
import bg.sofia.uni.fmi.mjt.show.ergenka.Ergenka;


public class ShowAPIImpl {

    private Ergenka[] ergenkas;
    private EliminationRule[] defaultEliminationRules;

    public ShowAPIImpl(Ergenka[] ergenkas, EliminationRule[] defaultEliminationRules) {
        // ergenkas
        if (ergenkas == null) {
            this.ergenkas = new Ergenka[0]; // или хвърли IllegalArgumentException, ако условието го изисква
        } else {
            this.ergenkas = new Ergenka[ergenkas.length];
            System.arraycopy(ergenkas, 0, this.ergenkas, 0, ergenkas.length);
        }

        // defaultEliminationRules
        if (defaultEliminationRules == null) {
            this.defaultEliminationRules = new EliminationRule[0];
        } else {
            this.defaultEliminationRules = new EliminationRule[defaultEliminationRules.length];
            System.arraycopy(defaultEliminationRules, 0, this.defaultEliminationRules, 0, defaultEliminationRules.length);
        }
    }

    Ergenka[] getErgenkas(){
        if (ergenkas == null ||  ergenkas.length == 0) {
            return null;
        }
        Ergenka[] ergenkasCopy = new Ergenka[ergenkas.length];
        System.arraycopy(ergenkas, 0, ergenkasCopy, 0, ergenkas.length);
        return ergenkasCopy;
    }

    void playRound(DateEvent dateEvent){
        for(Ergenka ergenka : ergenkas){
            organizeDate(ergenka, dateEvent);
        }
    }

    void eliminateErgenkas(EliminationRule[] eliminationRules){
        if(eliminationRules == null || eliminationRules.length == 0){
            if(this.defaultEliminationRules.length == 0){
                eliminationRules = new EliminationRule[]{new LowestRatingEliminationRule()};
            }else {
                eliminationRules = defaultEliminationRules;
            }
        }

        for(EliminationRule eliminationRule : eliminationRules){
            eliminationRule.eliminateErgenkas(ergenkas);
        }
    }

    void organizeDate(Ergenka ergenka, DateEvent dateEvent){
        ergenka.reactToDate(dateEvent);
    }

}
