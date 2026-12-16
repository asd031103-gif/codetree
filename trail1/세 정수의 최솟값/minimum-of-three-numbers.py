a, b, c = map(int, input().split())

if a <= b and a <= c:
    min_val = a
elif b <= a and b <= c:
    min_val = b
else:
    min_val = c

print(min_val)