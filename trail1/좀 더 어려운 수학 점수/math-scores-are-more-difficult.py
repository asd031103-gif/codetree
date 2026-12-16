X, Y = map(int, input().split())
C, D = map(int, input().split())

if X > C or (X == C and Y > D):
    print("A")
elif C > X or (X == C and D > Y):
    print("B")


