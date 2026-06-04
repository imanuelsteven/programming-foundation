class Customer:
    def __init__(self, name, age, salary, existing_loans):
        self.name = name
        self.age = age
        self.salary = salary
        self.existing_loans = existing_loans

    def show_summary(self): 
        print("Nama :", self.name)
        print("Usia :", self.age)
        print("Penghasilan :", self.salary)

    def debt_burden_ratio(self):
        dbr = (self.existing_loans/self.salary) * 100
        return dbr
    

customer_1 = Customer("Steven", 23, 10_000_000, 10_000_000)
customer_1.show_summary()
dbr = customer_1.debt_burden_ratio()
print("DBR : ", dbr,"%")