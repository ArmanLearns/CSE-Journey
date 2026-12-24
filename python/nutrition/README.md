# From a dictionary to two return values

[Example](servings.py) · [Tests](test_servings.py)

The exercise uses a dictionary of sample values. Each key maps to a pair of numbers for one serving. Look up the string key in the dictionary, then unpack the pair in the same order in which it was stored.

```python
calories, protein = foods[food]
return calories * quantity, protein * quantity
```

For `calculate("egg", 2)`, the lookup yields `(70, 6)`. The function returns `(140, 12)`. The caller can unpack this result into two variables. Printing alone would leave the caller with `None`.

The function handles one food at a time. The sample values use abstract serving sizes. An unknown food raises `KeyError`, and a negative quantity raises `ValueError`.
