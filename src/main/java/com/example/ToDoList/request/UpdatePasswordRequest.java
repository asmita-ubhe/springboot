package com.example.ToDoList.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class UpdatePasswordRequest {

    @NotEmpty(message = "old password is mandatory")
    @Size(min = 5,max = 20, message = "password contains atleast 5 character")
    private String oldpasswoord;

    @NotEmpty(message = "new password is mandatory")
    @Size(min = 5,max = 20, message = "password contains atleast 5 character")
    private String newpasswoord;

    @NotEmpty(message = "confirmed password is mandatory")
    @Size(min = 5,max = 20, message = "password contains atleast 5 character")
    private String newpasswoord2;

    public UpdatePasswordRequest(String oldpasswoord, String newpasswoord, String newpasswoord2) {
        this.oldpasswoord = oldpasswoord;
        this.newpasswoord = newpasswoord;
        this.newpasswoord2 = newpasswoord2;
    }

    public String getOldpasswoord() {
        return oldpasswoord;
    }

    public void setOldpasswoord(String oldpasswoord) {
        this.oldpasswoord = oldpasswoord;
    }

    public String getNewpasswoord() {
        return newpasswoord;
    }

    public void setNewpasswoord(String newpasswoord) {
        this.newpasswoord = newpasswoord;
    }

    public String getNewpasswoord2() {
        return newpasswoord2;
    }

    public void setNewpasswoord2(String newpasswoord2) {
        this.newpasswoord2 = newpasswoord2;
    }
}
