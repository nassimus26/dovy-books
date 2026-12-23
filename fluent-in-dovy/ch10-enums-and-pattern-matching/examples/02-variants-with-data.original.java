sealed interface Payment permits Card, Transfer, Cash {}
record Card(String number, String expiry) implements Payment {}
record Transfer(String iban) implements Payment {}
record Cash() implements Payment {}

static String describe(Payment p) {
    return switch (p) {
        case Card c -> "card ending " + c.number().substring(c.number().length() - 4);
        case Transfer t -> "transfer from " + t.iban();
        case Cash c -> "cash";
    };
}
