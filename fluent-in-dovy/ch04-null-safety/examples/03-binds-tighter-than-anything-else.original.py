def city_of(u: User) -> str:
    return u.address.city if u.address is not None else "unknown"
