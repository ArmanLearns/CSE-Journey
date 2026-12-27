import unittest

from servings import calculate, calculate_total


class ServingTests(unittest.TestCase):
    def test_multiple_servings(self):
        self.assertEqual(calculate("egg", 2), (140, 12))

    def test_fractional_serving(self):
        self.assertEqual(calculate("paneer", 0.5), (159.5, 10.5))

    def test_zero(self):
        self.assertEqual(calculate("rice", 0), (0, 0))

    def test_unknown_food(self):
        with self.assertRaises(KeyError):
            calculate("missing", 1)

    def test_negative(self):
        with self.assertRaises(ValueError):
            calculate("milk", -1)


class TotalTests(unittest.TestCase):
    def test_repeated_food(self):
        meals = [("egg", 2), ("rice", 1), ("egg", 1)]
        self.assertEqual(calculate_total(meals), (340, 21))

    def test_empty(self):
        self.assertEqual(calculate_total([]), (0, 0))

    def test_unknown_food_after_valid_entry(self):
        with self.assertRaises(ValueError):
            calculate_total([("egg", 2), ("missing", 1)])

    def test_nonpositive_quantity(self):
        for quantity in (0, -1):
            with self.subTest(quantity=quantity), self.assertRaises(ValueError):
                calculate_total([("rice", quantity)])


if __name__ == "__main__":
    unittest.main()
