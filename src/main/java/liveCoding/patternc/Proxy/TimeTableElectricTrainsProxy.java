package liveCoding.patternc.Proxy;

public class TimeTableElectricTrainsProxy implements TimetableTrain {
    private TimetableTrain timetableTrain = new TimetableElectricTrains();
    private String[] timeTable = null;

    @Override
    public String[] getTimeTable() {
        if (timeTable == null) {
            timeTable = timetableTrain.getTimeTable();
        }
        return timeTable;
    }

    @Override
    public String getTrainDepartureTime(String trainId) {
        if (timeTable == null) {
            timeTable = timetableTrain.getTimeTable();
        }
        for (int i = 0; i < timeTable.length; i++) {
            if (timeTable[i].startsWith(trainId + ";"))
                return timeTable[i];
        }
        return "";
    }

    public void clearTimeTable() {
        timeTable = null;
    }
}
