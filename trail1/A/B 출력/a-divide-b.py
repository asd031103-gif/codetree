from decimal import Decimal, ROUND_DOWN

x, y = map(int, input().split())
ans = (Decimal(x) / Decimal(y)).quantize(Decimal("0." + "0" * 20), rounding=ROUND_DOWN)
print(ans)