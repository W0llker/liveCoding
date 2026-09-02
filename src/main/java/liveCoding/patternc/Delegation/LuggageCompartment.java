package liveCoding.patternc.Delegation;

import java.util.ArrayList;
import java.util.List;

public class LuggageCompartment {
    private List<String> list = new ArrayList<String>();

    public LuggageCompartment() {

    }

    public void checkLuggage(String luggage) {
        //какой то код
        list.add(luggage);
    }
}
