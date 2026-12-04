import turtle
t=turtle.Turtle()

t1=turtle.Turtle()
t2=turtle.Turtle()
t3=turtle.Turtle()
t4=turtle.Turtle()
#рисование холста
t.goto(0,500)
t.goto(500,500)
t.goto(500,0)
t.goto(0,0)
#рисование холста
#рисование желтенькой черепашечки
t1.pencolor("yellow")
t1.begin_fill()
t1.penup()
t1.goto(50,200)
t1.pendown()
t1.goto(200,200)
t1.goto(200,50)
t1.goto(450,50)
#рисование желтенькой черепашечки
#рисование красненькой черепашечки
t2.pencolor("red")
t2.begin_fill()
t2.penup()
t2.goto(250,200)
t2.pendown()
t2.goto(250,350)
t2.goto(450,350)
#рисование красненькой черепашечки
#рисование голубенькой черепашечки
t3.pencolor("blue")
t3.begin_fill()
t3.penup()
t3.goto(200,200)
t3.pendown()
t3.goto(200,450)
t3.goto(450,450)
#рисование голубенькой черепашечки
#рисование зелененькой черепашечки
t4.pencolor("green")
t4.begin_fill()
t4.penup()
t4.goto(200,200)
t4.pendown()
t4.goto(250,200)
t4.goto(250,150)
t4.goto(450,150)
#рисование зелененькой черепашечки
