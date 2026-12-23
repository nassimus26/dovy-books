# Flask
@app.get("/hello")
def hello():
    return f"hello {request.args.get('name', 'world')}"
