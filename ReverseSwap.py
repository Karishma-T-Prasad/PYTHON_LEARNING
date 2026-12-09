n = int(input())
plants = list(map(int, input().split()))
a, b = map(int, input().split())
plants.reverse()
if a in plants and b in plants:
    i, j = plants.index(a), plants.index(b)
    plants[i], plants[j] = plants[j], plants[i]
print(plants)