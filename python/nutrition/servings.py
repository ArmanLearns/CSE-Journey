"""Practise dictionary lookup, tuple unpacking and a pair of return values."""

# Sample exercise data per serving (kcal, grams of protein).
# The exercise uses abstract servings, not weights or portion recommendations.
foods = {
    "egg": (70, 6),
    "chicken": (165, 31),
    "paneer": (319, 21),
    "rice": (130, 3),
    "milk": (120, 6),
}


def calculate(food, quantity):
    """Return calories and protein for a non-negative number of servings."""
    if quantity < 0:
        raise ValueError("Servings cannot be negative")
    calories, protein = foods[food]
    return calories * quantity, protein * quantity


def calculate_total(meals):
    """Sum (food, quantity) entries, each with a known food and positive quantity."""
    total_calories = total_protein = 0
    for food, quantity in meals:
        if food not in foods:
            raise ValueError("Food not found")
        if quantity <= 0:
            raise ValueError("Invalid quantity")
        calories, protein = calculate(food, quantity)
        total_calories += calories
        total_protein += protein
    return total_calories, total_protein


if __name__ == "__main__":
    calories, protein = calculate("egg", 2)
    print(f"Two servings of egg: {calories} kcal and {protein} g protein")
    meals = [("egg", 2), ("rice", 1), ("egg", 1)]
    calories, protein = calculate_total(meals)
    print(f"Total: {calories} kcal and {protein} g protein")
