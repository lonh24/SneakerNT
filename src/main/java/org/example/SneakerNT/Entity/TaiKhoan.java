package org.example.SneakerNT.Entity;

import java.util.Objects;

public class TaiKhoan {
    private String UserName;
    private String PassWord;
    private String Role;

    public TaiKhoan(String userName, String passWord, String role) {
        UserName = userName;
        PassWord = passWord;
        Role = role;
    }

    public TaiKhoan() {
    }

    public TaiKhoan(String userName, String role) {
        UserName = userName;
        Role = role;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getPassWord() {
        return PassWord;
    }

    public void setPassWord(String passWord) {
        PassWord = passWord;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TaiKhoan taiKhoan = (TaiKhoan) o;
        return Objects.equals(UserName, taiKhoan.UserName) && Objects.equals(PassWord, taiKhoan.PassWord) && Objects.equals(Role, taiKhoan.Role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(UserName, PassWord, Role);
    }

    @Override
    public String toString() {
        return "TaiKhoan{" +
                "UserName='" + UserName + '\'' +
                ", PassWord='" + PassWord + '\'' +
                ", Role='" + Role + '\'' +
                '}';
    }
}

