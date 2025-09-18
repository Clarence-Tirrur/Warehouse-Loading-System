package Torres;

class Item {
    private String code;
    private String name;
    private int quantity;

    public Item(String code, String name, int quantity) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return code + " | " + String.format("%-18s", name) + "| qty=" + quantity;
    }
}