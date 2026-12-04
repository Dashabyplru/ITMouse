import turtle
t=turtle.Turtle()
#фон
t.fillcolor("black")
t.begin_fill()
t.goto(0,500)
t.goto(770,500)
t.goto(770,-500)
t.goto(-770,-500)
t.goto(-770,500)
t.goto(0,500)
t.end_fill()
t.penup()
t.goto(0,-300)
#фон
#лицо смайлика
t.fillcolor("yellow")
t.begin_fill()
t.pendown()
t.circle(300)
t.end_fill()
t.penup()
t.goto(-100,100)
#лицо смайлика
#глазки смайлика
t.fillcolor("blue")
t.begin_fill()
t.pendown()
t.circle(50)
t.penup()
t.goto(100,100)
t.pendown()
t.circle(50)
t.end_fill()
t.penup()
t.goto(0,10)
#глазки смайлика
#носик смайлика
t.fillcolor("black")
t.width(10)
t.begin_fill()
t.pendown()
t.goto(0,-100)
t.end_fill()
t.penup()
t.goto(120,-180)
#носик смайлика
#ротик смайлика
t.fillcolor("black")
t.width(10)
t.begin_fill()
t.pendown()
t.goto(100,-200)
t.goto(-100,-200)
t.goto(-120,-180)
#ротик смайлика


