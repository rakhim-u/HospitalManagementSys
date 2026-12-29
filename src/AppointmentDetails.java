public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValid(date) ? date.trim() : "Not assigned";
        this.time = isValid(time) ? time.trim() : "Not assigned";
        this.room = isValid(room) ? room.trim() : "Not assigned";
    }

    private boolean isValid(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}