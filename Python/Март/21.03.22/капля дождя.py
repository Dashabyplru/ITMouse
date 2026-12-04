import random
import time
signs=["+","-","//","*"]
def calc(a,b,sign):
    if sign == "+":
        c = a + b
        return c
    if sign == "-":
        c = a - b
        return c
    if sign == "*":
        c = a * b
        return c
    if sign == "//":
        c = a // b
        return c
drop=5
while True:
    a=random.randrange(0,30)
    b=random.randrange(10,30)
    e=random.choice(signs)
    print(a,e,b)
    right=calc(a,b,e)
    answer=int(input("Введите правильный ответ: "))
    if answer == right:
        drop=drop-1
        print("Ура! Вы ответили правильно!У вас %s капелек"%drop)

    else:
        drop=drop+1
        print("К сожалению вы ответили неверно!У вас %s капелек"%drop)
    if drop==10:
        print("Увы, но вы проиграли!:(")
    elif drop==0:
        print("Юху! Ты выиграл!")
        break
 
        
        

