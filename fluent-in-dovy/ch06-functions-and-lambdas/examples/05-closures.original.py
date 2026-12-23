def total(xs):
    s = 0
    def add(x):
        nonlocal s              # without this, UnboundLocalError
        s += x
    for x in xs:
        add(x)
    return s
