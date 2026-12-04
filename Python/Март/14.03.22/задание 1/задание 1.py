import turtle
window=turtle.Screen()
window.setup(1000,500)

turtle.register_shape("GIF\\зеленая влево.gif")
turtle.register_shape("GIF\\зеленая вправо.gif")
turtle.register_shape("GIF\\желтая влево.gif")
turtle.register_shape("GIF\\желтая вправо.gif")
turtle.register_shape("GIF\\оранж влево.gif")
turtle.register_shape("GIF\\оранж вправо.gif")
turtle.register_shape("GIF\\фиол влево.gif")
turtle.register_shape("GIF\\фиол вправо.gif")

t1=turtle.Turtle()
t2=turtle.Turtle()
t3=turtle.Turtle()
t4=turtle.Turtle()


t1.penup()
t1.goto(0,200)
t1.pendown()
t1.shape("GIF\\зеленая влево.gif")
t2.penup()
t2.goto(0,150)
t2.pendown()
t2.shape("GIF\\желтая влево.gif")
t3.penup()
t3.goto(0,100)
t3.pendown()
t3.shape("GIF\\оранж влево.gif")
t4.penup()
t4.goto(0,50)
t4.pendown()
t4.shape("GIF\\фиол влево.gif")

num=1
def one():
    global num
    num=1
    
def two():
    global num
    num=2

def three():
    global num
    num=3

def four():
    global num
    num=4
    
def a():
    if num==1:
        t1.backward(10)
        t1.shape("GIF\\зеленая влево.gif")
    if num==2:
        t2.backward(10)
        t2.shape("GIF\\желтая влево.gif")
    if num==3:
        t3.backward(10)
        t3.shape("GIF\\оранж влево.gif")
    if num==4:
        t4.backward(10)
        t4.shape("GIF\\фиол влево.gif")
        
window.onkeypress(a,"Left")

def d():
    if num==1:
        t1.forward(10)
        t1.shape("GIF\\зеленая вправо.gif")
    if num==2:
        t2.forward(10)
        t2.shape("GIF\\желтая вправо.gif")
    if num==3:
        t3.forward(10)
        t3.shape("GIF\\оранж вправо.gif")
    if num==4:
        t4.forward(10)
        t4.shape("GIF\\фиол вправо.gif")
        
window.onkeypress(one,1)
window.onkeypress(two,2)
window.onkeypress(three,3)
window.onkeypress(four,4)
window.onkeypress(d,"Right")

def c():
    color=turtle.textinput("Гоночная трасса","Введите след машины: ")
    if num==1:
        t1.pencolor(color)
    if num==2:
        t2.pencolor(color)
    if num==3:
        t3.pencolor(color)
    if num==4:
        t4.pencolor(color)
    window.listen()
turtle.onkeypress(c)

window.listen()

                    




