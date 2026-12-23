# Python, asyncio: both functions must be `async def`
async def main():
    price, stock = await asyncio.gather(fetch_price("dovy-mug"),
                                        fetch_stock("dovy-mug"))
    print(f"price {price}, stock {stock}")
