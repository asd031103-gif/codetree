A, B = map(int, input().split())

result1 = 0
result2 = 0

if A < B :
    result1 += 1
else :
    result1 += 0

if B == A :
    result2 += 1
else :
    result2 += 0

print(result1,result2)

