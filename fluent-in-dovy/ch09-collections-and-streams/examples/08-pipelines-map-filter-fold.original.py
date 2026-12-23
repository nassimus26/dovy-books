paid = sum(o.total for o in orders if o.paid)
top = [o.id for o in sorted(orders, key=lambda o: o.total, reverse=True)[:2]]
