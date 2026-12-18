import pandas as pd

idCount = {}

with open('Day1.txt', 'r') as file:
    for l in file:
        l = l.strip()
        idCount[l] = idCount.get(l, 0) + 1

key = 1
for i in pd.Series(idCount).nsmallest(3).index:
    key *= int(i)

print(key)