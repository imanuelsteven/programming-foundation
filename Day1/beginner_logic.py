import re 
MINIMUM_AGE = 21
MINIMUM_SALARY = 3_000_000
pola = r"^[a-zA-Z]+$"

try:
    while True:
        nama = str(input("Masukan nama anda: ")).isalpha
        usia_input = input("Masukan usia anda: ")
        penghasilan_input = input("Masukan penghasilan anda: ")

        if not re.match(pola, nama):
            raise ValueError("Nama hanya boleh berisi huruf")
        elif not re.match(r"^\d+$", usia_input):
            raise ValueError("Usia Harus angka!")

        usia = int(usia_input)
        penghasilan = float(penghasilan_input)
        
        if usia >= MINIMUM_AGE and penghasilan >= MINIMUM_SALARY:
            print(f"Halo {nama}, Kamu eligible!")
        else:
            print(f"Halo {nama}, Kamu tidak eligible!")
            break
except ValueError as error:
    print(error)

