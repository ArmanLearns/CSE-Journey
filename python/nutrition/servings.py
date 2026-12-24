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


if __name__ == "__main__":
    calories, protein = calculate("egg", 2)
    print(f"Two servings of egg: {calories} kcal and {protein} g protein")
