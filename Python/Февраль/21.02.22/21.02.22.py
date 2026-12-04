import turtle
import time
import random
t=turtle.Turtle()
w=turtle.window_width()
radius=random.randrange(50,70)
h=turtle.window_height()
color= ['red','green','yellow','white']
scr=turtle.Screen()
scr.bgcolor("black")
while True:
    f=random.randrange(-w//2,w//2)
    z=random.randrange(-h//2,h//2)
    t.pencolor(random.choice(color))
    t.begin_fill()
    t.penup()
    t.goto(f,z)
    t.pendown()
    t.circle(radius)







def season(a):        
   if a==12 or a==1 or a==2:
     print("Ваше время года-зима")
   if a==3 or a==4 or a==5:
     print("Ваше время года-весна")
   if a==6 or a==7 or a==8:
     print("Ваше время года-лето")
   if a==9 or a==10 or a==1:
     print("Ваше время года-осень")
return a
a=int(input("Введите месяц его цифрой ")
season(a)


    
    



    
 
