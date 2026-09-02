package liveCoding.patternc.Delegation;

public class FlightSeqment {
    public LuggageCompartment luggage;

    public FlightSeqment(LuggageCompartment luggage) {
        this.luggage = luggage;
    }

    //Это и есть делегирование
    public void checkLuggage(String piece) {
        luggage.checkLuggage(piece);
    }
}
