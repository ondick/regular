public class Adresa {
    private String ipAdresa;

    public Adresa(String ipAdresa) {
        this.setIpAdresa(ipAdresa);
    }

    public String getIpAdresa() {
        return ipAdresa;
    }

    public void setIpAdresa(String ipAdresa) {
        if (ipAdresa.matches("^((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.){3}(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])$")){
            this.ipAdresa = ipAdresa;
        }
        else {throw  new IllegalArgumentException("Invalid IP address");}
    }

    @Override
    public String toString() {
        return "Adresa{" +
                "ipAdresa='" + ipAdresa + '\'' +
                '}';
    }
}
