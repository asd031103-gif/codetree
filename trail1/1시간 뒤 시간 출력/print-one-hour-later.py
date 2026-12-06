a = input().split(":")

arr = a
x = int(arr[0])
y = int(arr[1])

print(x+1, y, sep=(":"))


#2개로 입력 받을 때
# x = int(input().split(":")[0])
# y = int(input().split(":")[1])
#print(f"{x+1}:{y}")

#한 줄로 입력 받을 때
# x, y = map(int, input(), split(":"))
# print(f"{x+1}:{y}")
