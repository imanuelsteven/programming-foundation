from baca_data import baca_file
from logical_function import eligible_check

import sys
if len(sys.argv) < 2:
    print("Masukkan file path CSV.")
    exit()

file_path = sys.argv[1]
data = baca_file(file_path) # return data 
for row in (data):
    name = row['nama']
    age = int(row['usia'])
    salary = float(row['penghasilan'])

    decision = eligible_check(age, salary)
    print(f"Nama {name}, Usia {age}, Salary Rp.{salary} -> Decision : {decision}")