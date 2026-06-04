applicants = [
    "Rina",
    "Budi",
    "Andi",
    "Sari",
]

existing_loans = [
    "Budi",
    "Budi",
    "Sari"
]

loan_set = set(existing_loans)
print(loan_set)

for applicant in applicants:
    if applicant in loan_set:
        print(applicant, "--> Hutang/Manual Review")
    else :
        print(applicant, '-- > Normal')