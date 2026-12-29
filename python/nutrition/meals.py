"""Save and reload whole servings, one entry per line."""

from pathlib import Path

from servings import calculate_total, foods

MEAL_FILE = Path(__file__).with_name("meals.txt")


def parse_meal(line):
    food, quantity = line.split()
    food = food.lower()
    quantity = int(quantity)
    if food not in foods or quantity <= 0:
        raise ValueError("Expected a known food and a positive integer")
    return food, quantity


def load_meals(path=MEAL_FILE):
    meals = []
    try:
        with path.open(encoding="utf-8") as file:
            for line in file:
                if not line.strip():
                    continue
                try:
                    meals.append(parse_meal(line))
                except ValueError:
                    print("Skipping invalid entry")
    except FileNotFoundError:
        return []
    return meals


def save_meal(food, quantity, path=MEAL_FILE):
    food, quantity = parse_meal(f"{food} {quantity}")
    with path.open("a+b") as file:
        # A hand-edited last line may lack a newline.
        if file.tell():
            file.seek(-1, 2)
            if file.read(1) != b"\n":
                file.write(b"\n")
        file.write(f"{food} {quantity}\n".encode("utf-8"))


def main():
    meals = load_meals()
    print("Foods:", ", ".join(foods))
    while True:
        calories, protein = calculate_total(meals)
        print(f"Total: {calories} kcal and {protein} g protein")
        line = input("Food and quantity (or done to exit): ").strip()
        if line.lower() == "done":
            break
        try:
            food, quantity = parse_meal(line)
        except ValueError:
            print("Enter a known food and a positive whole number.")
            continue
        save_meal(food, quantity)
        meals.append((food, quantity))


if __name__ == "__main__":
    main()
