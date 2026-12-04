import turtle
import random
t=turtle.Turtle()
color= ['red','green','yellow','white']
f=random.choice(color)
radius=random.randrange(50,100,10)
figura = input("Что вы хотите нарисовать(m-многоугольник,r-розетка)?")
storona = int(input("Сколько сторон или окружностей нужно нарисовать?"))
if figura=='r':
 for i in range(1,storona,1):
   i=360/storona
   t.pencolor(f)
   t.circle(radius)
   t.left(i)
if figura=='m':
 for i in range(1,storona+1,1):
   i=360/storona
   t.pencolor(f)
   t.begin_fill()
   t.forward(radius)
   t.left(i)
   
  
   
 
 
 
 
 
 
