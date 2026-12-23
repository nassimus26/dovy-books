from dataclasses import dataclass

@dataclass
class Card:
    number: str
    expiry: str

@dataclass
class Transfer:
    iban: str

@dataclass
class Cash:
    pass

Payment = Card | Transfer | Cash

def describe(p: Payment) -> str:
    match p:
        case Card(number=n):
            return f"card ending {n[-4:]}"
        case Transfer(iban=i):
            return f"transfer from {i}"
        case Cash():
            return "cash"
