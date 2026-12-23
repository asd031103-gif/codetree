count = 0 
count2 = 0

for i in range (10) :
    i = int(input())
    if i % 3 == 0 :
        count +=1
    if i % 5 == 0 :
        count2 +=1

print(count, count2, end =" ")