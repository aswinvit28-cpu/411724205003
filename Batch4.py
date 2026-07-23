l = [1, 2, 3.4566, "Hi", True]
l.append(3)
print(l)
print(l.index("Hi"))
l.pop()
print(l)

s = set()
print(type(s))
s.add(1)
s.add(1)
print(s)

d = {1: 'A', 2: 'B', 3:'C'}
print(d.values())
print(d.keys())
for k, v in d.items():
    print(k, v)

L = [1, 2, 3, 4, 5, 1, 1, 3, 4, 5, 6] 
from collections import Counter
freq = Counter(L)
print(freq)

L = [1, 2, 3, 4, 5, 1, 1, 3, 4, 5, 6]

new_l = [0, 0, 0, 0, 0, 0, 0]   # 7 elements (index 0 to 6)

for i in L:
    new_l[i] += 1

print(new_l)

for i in range(1, 7):
    print(i, ":", new_l[i])

    l = [1, 2, 3]
    from itertools import permutations
    p = permutations(l)
    for i in p:
        print(i)

from itertools import combinations
for i in range(1, len(l)+1):
    for j in combinations(l, i):
        print(j)

def function1(salary):
    print(salary)

function1(50000)


class Class1:
    def __init__(self, i):
        self.i = i

    def function1(self):
        print(self.i)
    def function2(self, j):
        print(j)    


obj = Class1(1)
obj.function1()
obj.function2(2)




import json

d = {
    "name": "Aswin",
    "age": 20
}

# Write to file
with open("userBatch4.json", "w") as file:
    json.dump(d, file)

# Read from file
with open("userBatch4.json", "r") as file:
    data = json.load(file)

print(data)
print(type(data))




