public class Stato {
    private String status;
    private String timestamp;

    @Override
    public String toString() {
        return status + "\t" + timestamp;
    }
}
