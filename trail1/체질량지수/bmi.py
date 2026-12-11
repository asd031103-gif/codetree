h,w = map(int, input().split())


b = (10000*w) // (h*h)

if b < 24:
    print(b)
elif b >=25:
    print(b)
    print("Obesity")