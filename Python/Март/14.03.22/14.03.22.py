import turtle
window=turtle.Screen()
t=turtle.Turtle()
window.setup(1000,600)
def fun(x,y):
    t.goto(x,y)
    
def u():
    print("Обработчик события вызван")
    t.penup()
window.onkeypress(u,"Up")

def d():
    print("Обработчик события вызван")
    t.pendown()
window.onkeypress(d,"Down")

window.onclick(fun,btn=1)

window.listen()

    


