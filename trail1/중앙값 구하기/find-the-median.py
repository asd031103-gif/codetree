a, b, c = map(int, input().split())

mid = a

if (b > mid and b < c) or (b> c and b < mid) :
    mid = b

if (c > mid and c < b) or (c > b and c < mid) :
    mid = c


print(mid)

