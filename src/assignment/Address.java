/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

/**
 *
 * @author Yong
 */
public class Address {

    private String unit;
    private String street;
    private String city;
    private String state;
    private String zip;

    public Address() {
        //
    }

    public Address(String unit, String street, String city, String state, String zip) {
        this.unit = unit;
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    // Methods
    public String getFullAddress() {
        return unit + ", " + street + ", " + zip + ", " + city + ", " + state;
    }

    public boolean cityVal(String city) {
        String regex = "[a-zA-Z ]+";

        if (city.matches(regex) == true) {
            return true;
        }

        System.out.println("*** Invalid city. Alphabets only. ***\n");
        return false;
    }

    public boolean stateVal(String state) {
        String stateList[] = {"johor", "kedah", "kelantan", "melacca", "negeri sembilan", "pahang", "penang", "perak", "perlis", "sabah", "sarawak", "selangor", "terengganu",
            "kuala lumpur", "labuan", "putrajaya"};

        for (String s : stateList) {
            if (state.toLowerCase().equals(s) == true) {
                return true;
            }
        }
        System.out.println("*** Invalid state. ***\n");
        return false;
    }

    public boolean zipVal(String zip) {
        String regex = "\\d{5}";

        if (zip.length() == 5) {
            if (zip.matches(regex) == true) {
                return true;
            }
        }
        System.out.println("*** Invalid zip code. 5 digits only. ***\n");
        return false;
    }

    @Override
    public String toString() {
        return unit + "%" + street + "%" + city + "%" + state + "%" + zip;
    }

}
