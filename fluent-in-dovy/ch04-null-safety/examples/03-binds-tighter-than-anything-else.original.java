static String cityOf(User u) {
    return Optional.ofNullable(u.address())
            .map(Address::city)
            .orElse("unknown");
}
