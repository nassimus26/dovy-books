def line_total(unit_cents, quantity):
    return unit_cents * quantity

def discount(total, percent=10):
    return total * percent // 100

def describe(name, total):
    return f"{name}: {total} cents"

t = line_total(1200, 3)
print(describe("mugs", t - discount(t)))
