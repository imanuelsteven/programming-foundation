class Customer :
    def __init__(self, name, age, salary):
        self.name = name
        self.age = age
        self.salary = salary

class RiskAssesor :
    def assess (self, customer):
        MANUAL_REVIEW_SALARY = 3_000_000 
        MIN_SALARY = 8_000_000 
        MIN_AGE = 21
        
        if customer.age < MIN_AGE :
            return "Not Eligible!"
        elif customer.salary > MIN_SALARY :
            return "Eligible!"
        elif customer.salary > MANUAL_REVIEW_SALARY :
            return "Manual Review!"
        else :
            return "Not Eligible!"
        
