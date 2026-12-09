bal=int(input("enter amount to be paid:"))
#paid=int(input("enter paid amount:"))
#balance= paid - amt
amt=758
paid=1000
#bal=242
x=bal//100
y=bal%100
z=y//50
y=y%50
a=y//20
y=y%20
b=y//10
y=y%10
d=y//5
y=y%5
c=y//2
y=y%2
print(x,"number of 100 notes,",z,"number of 50 notes,",a,"number of 20 notes,",b,"number of 10 notes,",c,"number of 2 coins,",y,"number of 1 coins")
sum=x+z+y+a+b+c+d
print(sum)