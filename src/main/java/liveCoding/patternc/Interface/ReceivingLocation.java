package liveCoding.patternc.Interface;

public class ReceivingLocation implements AddressIF {
    private String address;
    private String postCode;

    @Override
    public String getAddress() {
        return "";
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getPostCode() {
        return "";
    }

    @Override
    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }
}
