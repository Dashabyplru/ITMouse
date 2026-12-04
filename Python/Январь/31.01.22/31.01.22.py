import turtle
t = turtle.Turtle()
#a = int(input("Какова должна быть длина вашего прямоугольника? "))
#b = int(input("Какова должна быть ширина вашего прямоугольника? "))
#S = a*b
#print("Площадь вашего прямоугольника составляет " + str(S))

#wheather = "жаркий"
#time = "последнее"
#print("Вчера был самый" + wheather,"день в нашем городе за" + time"время")


#wheather = "жаркий"
#time = "последнее"
#raiting = "Вчера был самый жаркий %s день в нашем городе за %s время. "
#print(raiting %(wheather,time))


#print("поворот".replace("о","А",2))


#children = 7
#chocolates = 22
#chocolatesForMe = chocolates%children
#print(chocolatesForMe)



t.pencolor("purple")
t.begin_fill()
t.left(90)
t.forward(90)
t.end_fill()

t.pencolor("blue")
t.width(3)
t.begin_fill()
t.up()
t.right(90)
t.forward(90)
t.down()
t.forward(90)
t.backward(45)
t.end_fill()

t.pencolor("yellow")
t.width(7)
t.begin_fill()
t.up()
t.right(90)
t.down()
t.forward(90)
t.end_fill()

t.pencolor("red")
t.width(3)
t.begin_fill()
t.up()
t.left(90)
t.forward(45)
t.down()
t.left(180)
t.forward(90)
t.end_fill()


















