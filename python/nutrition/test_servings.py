import unittest

from servings import calculate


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


if __name__ == "__main__":
    unittest.main()
