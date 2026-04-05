package com.nike.elevator.models;

public class Button {
    private String buttonInfo;
    private ButtonType buttonType;

    public String getNumber() {
        return buttonInfo;
    }

    public void setNumber(String buttonInfo) {
        this.buttonInfo = buttonInfo;
    }

    public ButtonType getButtonType() {
        return buttonType;
    }

    public void setButtonType(ButtonType buttonType) {
        this.buttonType = buttonType;
    }
}
