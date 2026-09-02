package liveCoding.patternc.Interface;

import java.awt.*;

public class AddressPanel extends Panel {
    private AddressIF data;

    public void setData(AddressIF data) {
        this.data = data;
    }

    public void save() {
        if (data == null) {
//            data.setAddress(addressField.getText());
//            data.setPostalCode(postalCodeField.getText());
        }
    }
}
