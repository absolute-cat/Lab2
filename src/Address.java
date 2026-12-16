/**
 * Домашня адреса студента: вулиця, будинок, квартира.
 */
public class Address {
    private final String street;
    private final String house;
    private final String apartment;

    public Address(String street, String house, String apartment) {
        // прибираємо "вул." / "вулиця" на початку, бо префікс додається у toString()
        this.street = street.replaceFirst("(?iu)^(вул\\.|вулиця)\\s*", "");
        this.house = house;
        this.apartment = apartment;
    }

    public String getStreet() {
        return street;
    }

    public String getHouse() {
        return house;
    }

    public String getApartment() {
        return apartment;
    }

    @Override
    public String toString() {
        return "вул. " + street + ", буд. " + house + ", кв. " + apartment;
    }
}
