import unittest;
from RiskAssesment import eligible_check

def steven_ganteng ():
    return False

class TestLoanAssesment(unittest.TestCase):

    def test_customer_eligible(self):
        result = eligible_check(25,12_000_000)
        self.assertEqual(result, "Eligible!")

    def test_customer_noteligible(self):
        result = eligible_check(12 ,2_000_000)
        self.assertEqual(result, "Not Eligible!")

    def test_customer_manuel_review(self):
        result = eligible_check(25,4_000_000)
        self.assertEqual(result, "Manual Review ya!")
 
    def test_steven(self):
        result = steven_ganteng()
        self.assertFalse(result)
    
if __name__ == "__main__":
    unittest.main()