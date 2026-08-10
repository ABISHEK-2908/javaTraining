class CountryBase {
    String countryName() {
        return "India";
    }
}

class State extends CountryBase {
    String stateName() {
        return "Tamil Nadu";
    }
}

class District extends State {
    String districtName() {
        return "Coimbatore";
    }
}

class Country {
    public static void main(String[] args) {

        CountryBase c = new District();   // Upcasting

        District d = (District) c;         // Downcasting

        System.out.println(
            d.districtName() +
            " is one of the districts of " +
            d.stateName() +
            " in the country " +
            d.countryName()
        );
    }
}