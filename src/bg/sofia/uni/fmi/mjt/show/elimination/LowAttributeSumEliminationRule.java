package bg.sofia.uni.fmi.mjt.show.elimination;

import bg.sofia.uni.fmi.mjt.show.ergenka.Ergenka;

public class LowAttributeSumEliminationRule implements EliminationRule {

    private int threshold;
    public LowAttributeSumEliminationRule(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public Ergenka[] eliminateErgenkas(Ergenka[] ergenkas) {
        if (ergenkas==null || ergenkas.length == 0) { return ergenkas; }

        int numOfEliminatedErgenkas = 0;

        for (int i = 1; i < ergenkas.length; i++) {
            if(ergenkas[i].getRomanceLevel() + ergenkas[i].getHumorLevel() < threshold) {
                numOfEliminatedErgenkas++;
            }
        }

        Ergenka[] remainingErgenkas = new Ergenka[ergenkas.length - numOfEliminatedErgenkas];
        int remainingErgenkasIndex = 0;
        for(int i = 0; i < ergenkas.length; i++) {
            if(ergenkas[i].getRomanceLevel() + ergenkas[i].getHumorLevel() >= threshold) {
                remainingErgenkas[remainingErgenkasIndex] = ergenkas[i];
                remainingErgenkasIndex++;
            }
        }
        return remainingErgenkas;
    }
}

