public class Datum {
    private String date;
    //private String date2;

    public Datum(String date/*, String date2*/) {
        this.setDate(date);
        //this.
    }

    public void setDate(String date) {
        if (date.matches("^(0[1-9]|1[0-9]|2[0-9]|3[0-1])\\.(0[1-9]|1[0-2])\\.\\d{4}$")) {
            this.date = date;
        }
        else {throw  new IllegalArgumentException("Invalid date");}
    }

    @Override
    public String toString() {
        return "Datum{" +
                "date='" + date + '\'' +
                '}';
    }
}
