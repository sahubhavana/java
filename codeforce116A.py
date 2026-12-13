n=int(input())
current = 0;
maxCapacity = 0;
for i in range(n):
    a,b=map(int,input().split())
    
    current=current-(a+b)
    
    maxCapacity=max(maxCapacity,current)
    
print(maxCapacity)
