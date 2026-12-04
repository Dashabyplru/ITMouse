import turtle
import time
import random
t=turtle.Turtle()
radius=random.randrange(90,120)
color= ['red','green','yellow','purple','blue','black','orange']
t.speed("fastest")
def cryghoqek(color):
    t.color(random.choice(color))
    t.begin_fill()
    t.circle(radius)
    t.end_fill()
    cryghoqek(color)       
for i in range(1,100,1):
    cryghoqek(color) 
    t.clear()
    time.sleep(1)
