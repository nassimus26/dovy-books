from dataclasses import dataclass

@dataclass(frozen=True)
class Order:
    customer: str
    amount: float
    paid: bool

def big_unpaid(orders: list[Order], limit: float) -> list[str]:
    return [o.customer for o in orders if not o.paid and o.amount > limit]

def main() -> None:
    orders = [
        Order("Ada", 120.0, False),
        Order("Grace", 40.0, False),
        Order("Linus", 300.0, True),
        Order("Barbara", 75.5, False),
    ]
    names = big_unpaid(orders, 50.0)
    print(f"{len(names)} unpaid orders over 50: {names}")
    total = 0.0
    for o in orders:
        if not o.paid:
            total += o.amount
    print(f"owed: {total}")

if __name__ == "__main__":
    main()
