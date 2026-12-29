import unittest
from pathlib import Path
from tempfile import TemporaryDirectory

from meals import load_meals, save_meal
from servings import calculate_total


class MealFileTests(unittest.TestCase):
    def setUp(self):
        directory = TemporaryDirectory()
        self.addCleanup(directory.cleanup)
        self.path = Path(directory.name) / "meals.txt"

    def test_missing_file(self):
        self.assertEqual(load_meals(self.path), [])

    def test_repeated_entries_survive_reload(self):
        entries = [("egg", 2), ("rice", 1), ("egg", 1)]
        for food, quantity in entries:
            save_meal(food, quantity, self.path)
        meals = load_meals(self.path)
        self.assertEqual(meals, entries)
        self.assertEqual(calculate_total(meals), (340, 21))

    def test_skip_bad_lines_and_keep_valid_entries(self):
        self.path.write_text("EGG 2\n\nbad\nmilk x\nmissing 1\nrice 0\nrice 1\n",
                             encoding="utf-8")
        self.assertEqual(load_meals(self.path), [("egg", 2), ("rice", 1)])

    def test_append_after_missing_newline(self):
        self.path.write_text("rice 1", encoding="utf-8")
        save_meal("milk", 2, self.path)
        self.assertEqual(load_meals(self.path), [("rice", 1), ("milk", 2)])

    def test_invalid_entries_are_never_saved(self):
        for entry in [("unknown", 1), ("egg", 0), ("egg", -1), ("egg", 1.5)]:
            with self.subTest(entry=entry), self.assertRaises(ValueError):
                save_meal(*entry, self.path)
        self.assertFalse(self.path.exists())
