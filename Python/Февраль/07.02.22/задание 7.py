import turtle
t = turtle.Turtle()
t.penup()
for i in range(1,90,9):
    t.right(90)
    t.forward(i)
    t.right(270)
    t.pendown()
    t.circle(i)
    t.penup()
    t.home()
   
    
