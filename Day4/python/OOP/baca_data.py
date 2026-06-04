import csv


# Baca File
def baca_file(file_path): 
    data = []

    with open(file_path, "r", newline="", encoding="utf-8") as file:
        reader = csv.DictReader(file, delimiter=",")
        for row in reader:
            customer = {
                "name": row["name"],
                "age": int(row["age"]),
                "salary": float(row["salary"])
            }
            data.append(customer)

    
    return data

# Output
def output_check(customer, decision):
    print("Nama :", customer.name)
    print("Usia :", customer.age)
    print("Penghasilan :", customer.salary)
    print("Decision:", decision)
    print("===========================")


# Update Summary
def update_summary(summary, decision):
    summary[decision] += 1

def print_summary(summary):
    print("\nSummary:")
    print(summary)