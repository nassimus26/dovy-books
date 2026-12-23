by_customer = defaultdict(int)
for o in orders:
    if o.paid:
        by_customer[o.customer] += o.total
