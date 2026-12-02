package Kitchen.model;

public final class menu {
    private menu() {
    }

    public static int price(String item)
            throws ItemUnavailableException {

        switch (item) {
            case "Pizza":
                return 300;

            case "Pasta":
                return 250;

            case "Soup":
                return 150;

            default:
                throw new ItemUnavailableException(item);
        }
    }
}
