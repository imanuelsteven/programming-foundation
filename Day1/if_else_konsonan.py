vocal = "aiueo"

while True:
    huruf = input("Masukan huruf: ").lower()
    print (f"{huruf} Huruf vocal") if huruf in vocal else print(f"{huruf} adalah konsonan!")