nama = input("Masukan nama anda: ")
umur =int(input("Masukan Usia anda: "))
penghasilan = float(input("Masukan Penghasilan anda :"))

while True :
    if umur >= 21 and penghasilan >= 8_000_000 :
        print("Eligible")
    elif umur >= 21 and penghasilan >= 3_000_000 :
        print("Manual Review!")
    else :
        print("Not Eligble")