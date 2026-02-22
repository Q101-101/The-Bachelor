package bg.sofia.uni.fmi.mjt.show.elimination;

import bg.sofia.uni.fmi.mjt.show.ergenka.Ergenka;

public class LowestRatingEliminationRule implements EliminationRule {

    public LowestRatingEliminationRule(){}

    @Override
    public Ergenka[] eliminateErgenkas(Ergenka[] ergenkas) {
        if (ergenkas==null || ergenkas.length == 0) {
            return ergenkas;
        }

        int minErgenkaNum = 1;
        int minErgenkaRating = ergenkas[0].getRating();

        for (int i = 1; i < ergenkas.length; i++) {
            if(ergenkas[i].getRating() == minErgenkaRating) {
                minErgenkaNum++;
            }else if(ergenkas[i].getRating() < minErgenkaRating) {
                minErgenkaNum = 1;
                minErgenkaRating = ergenkas[i].getRating();
            }
        }

        Ergenka[] remainingErgenkas = new Ergenka[ergenkas.length - minErgenkaNum];
        int remainingErgenkasIndex = 0;

        for(int i = 0; i < ergenkas.length; i++) {
            if(ergenkas[i].getRating() > minErgenkaRating) {
                remainingErgenkas[remainingErgenkasIndex] = ergenkas[i];
                remainingErgenkasIndex++;
            }
        }

        return remainingErgenkas;
    }
}
