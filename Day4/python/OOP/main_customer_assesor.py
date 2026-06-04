from customer_check import Customer, RiskAssesor
from baca_data import baca_file,output_check, update_summary, print_summary


import sys
if len(sys.argv) < 2:
    print("Masukkan file path CSV.")
    exit()

summary = {
    "Not Eligible!" : 0,
    "Eligible!" : 0,
    "Manual Review!" : 0
}

file_path = sys.argv[1]
data = baca_file(file_path) 

try : 
    for row in (data):
        customer = Customer(str(row["name"]),int(row['age']), float(row['salary']))
        decision = RiskAssesor().assess(customer)
        output_check(customer,decision)
        update_summary(summary, decision)
    print_summary(summary)
        
        
except ValueError : 
    print("Gagal membuka file")
print("Udah Selesai!")
    