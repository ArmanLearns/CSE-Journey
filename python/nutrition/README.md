# From a dictionary to two return values

[Example](servings.py) · [Tests](test_servings.py)

The exercise uses a dictionary of sample values. Each key maps to a pair of numbers for one serving. Look up the string key in the dictionary, then unpack the pair in the same order in which it was stored.

```python
calories, protein = foods[food]
return calories * quantity, protein * quantity
```

For `calculate("egg", 2)`, the lookup yields `(70, 6)`. The function returns `(140, 12)`. The caller can unpack this result into two variables. Printing alone would leave the caller with `None`.

The function handles one food at a time. The sample values use abstract serving sizes. An unknown food raises `KeyError`, and a negative quantity raises `ValueError`.

## Accumulate multiple entries

`calculate_total` starts both totals at zero and calls `calculate` once per valid entry. A list preserves repeated foods, so the last egg adds to the first two.

| Entry | Running calories (kcal) | Running protein (g) |
| --- | ---: | ---: |
| `("egg", 2)` | 140 | 12 |
| `("rice", 1)` | 270 | 15 |
| `("egg", 1)` | 340 | 21 |

Returning after the loop gives `(340, 21)`. Returning inside the loop would stop at `(140, 12)`. An empty list leaves both totals at zero.

The single-food function accepts zero. Each entry in `calculate_total` must have a positive quantity and a known food. Either violation raises `ValueError` so the caller never receives a partial total.

For n entries, the loop takes O(n) expected time and O(1) extra space.

## Save and reload entries

Run `python3 python/nutrition/meals.py` from the repository root. Enter a food and a positive whole number on each line, then enter `done` to exit. For example, try these entries with an empty file.

```text
egg 2
rice 1
egg 1
done
```

Run the program again to see the same total of 340 kcal and 21 g protein. [The program](meals.py) appends each valid entry immediately to a local `meals.txt` beside the script. Git ignores that file. Rename it while the program is closed to start fresh.

The loader treats a missing file as empty, ignores blank lines and skips invalid entries while keeping the valid ones. [File tests](test_meals.py) use temporary directories so they leave local entries alone.
