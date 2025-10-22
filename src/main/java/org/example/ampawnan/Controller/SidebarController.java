package org.example.ampawnan.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;

public class SidebarController {
    @FXML
    private ToggleButton dashboardBtn;

    @FXML
    private ToggleButton applicationsBtn;

    @FXML
    private ToggleButton petBtn;

    @FXML
    private ToggleButton scheduleBtn;

    private ToggleGroup menuGroup;

    public void initialize(){
        menuGroup = new ToggleGroup();

        dashboardBtn.setToggleGroup(menuGroup);
        applicationsBtn.setToggleGroup(menuGroup);
        petBtn.setToggleGroup(menuGroup);
        scheduleBtn.setToggleGroup(menuGroup);

        dashboardBtn.setSelected(true);
    }



    @FXML
    private void handleMenuAction() {
        ToggleButton selected = (ToggleButton) menuGroup.getSelectedToggle();

        if (selected == dashboardBtn) {
            System.out.println("Dashboard selected");
            // TODO: Load Dashboard View
        } else if (selected == applicationsBtn) {
            System.out.println("Applications selected");
            // TODO: Load Applications View
        } else if (selected == petBtn) {
            System.out.println("Pet Management selected");
            // TODO: Load Pet Management View
        } else if (selected == scheduleBtn) {
            System.out.println("Schedule selected");
            // TODO: Load Schedule View
        }
    }



}
