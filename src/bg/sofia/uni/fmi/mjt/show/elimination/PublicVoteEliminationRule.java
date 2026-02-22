package bg.sofia.uni.fmi.mjt.show.elimination;

import bg.sofia.uni.fmi.mjt.show.ergenka.Ergenka;

public class PublicVoteEliminationRule implements EliminationRule{
    private final String[] votes;

    public PublicVoteEliminationRule(String[] votes) {
        this.votes = new String[votes.length];
        System.arraycopy(votes, 0, this.votes, 0, votes.length);
    }

    @Override
    public Ergenka[] eliminateErgenkas(Ergenka[] ergenkas) {
        if (ergenkas == null || ergenkas.length == 0 || votes.length == 0) { return ergenkas; }

        String votedOut = "";
        int counter = 0;

        for(int i = 0; i < votes.length; i++){
            if(this.votes[i] != null && votes[i].equals(votedOut)){
                counter++;
            }else if(counter == 0) {
                votedOut = votes[i];
                counter++;
            }else{
                counter--;
            }
        }

        counter = 0;

        for(int i = 0; i < this.votes.length; i++){
            if(this.votes[i] != null && this.votes[i].equals(votedOut)){
                counter++;
            }
        }

        if(counter <= votes.length/2){
            return ergenkas;
        }

        Ergenka[] remainingErgenkas = new Ergenka[ergenkas.length-1];
        int remainingErgenkasIndex = 0;
        for(int i = 0; i < ergenkas.length; i++) {
            if(! ergenkas[i].getName().equals(votedOut)) {
                remainingErgenkas[remainingErgenkasIndex] = ergenkas[i];
                remainingErgenkasIndex++;
            }
        }
        return remainingErgenkas;
    }
}
