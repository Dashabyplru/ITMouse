import turtle
t=turtle.Turtle()
class MyTurtle:
    dlina=0
    prom=0
    col=0

dlina=int(input("Введите размер линии "))
prom=int(input("Какой размер промежутка "))
col=int(input("Сколько повторов разрывов вы хотите что б было? "))
spl=(dlina-(prom*col))/(col-1)
for i in range(0,col,1):
    t.forward(prom)
    t.penup()
    t.forward(spl)
    t.pendown()
