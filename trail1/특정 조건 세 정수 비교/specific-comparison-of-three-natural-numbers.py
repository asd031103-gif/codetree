a, b, c = map(int, input().split())

f_min = 1 if a == min(a, b, c) else 0
same = 1 if a == b == c else 0

print(f_min, same)
