
package com.example.demo;

public class BookingRequest {

    private String fromstn;
    private String tostn;
    private String doj;
    private String pnr;
    private int age;
    private String gender;

    public String getFromstn() {
        return fromstn;
    }

    public void setFromstn(String fromstn) {
        this.fromstn = fromstn;
    }

    public String getTostn() {
        return tostn;
    }

    public void setTostn(String tostn) {
        this.tostn = tostn;
    }

    public String getDoj() {
        return doj;
    }

    public void setDoj(String doj) {
        this.doj = doj;
    }

    public String getPnr() {
        return pnr;
    }

    public void setPnr(String pnr) {
        this.pnr = pnr;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
