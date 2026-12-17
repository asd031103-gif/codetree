cold1, a = input().split()
cold2, b = input().split()
cold3, c = input().split()

a, b, c = map(int, (a, b, c))

count = 0

# 1번 사람 (cold1, a)
if cold1 == "Y" and a >= 37:
    count += 1

# 2번 사람 (cold2, b)
if cold2 == "Y" and b >= 37:
    count += 1

# 3번 사람 (cold3, c)
if cold3 == "Y" and c >= 37:
    count += 1

if count >= 2:
    print("E")
else:
    print("N")