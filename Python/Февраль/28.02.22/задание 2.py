class Animals:
    name=" "
    age=0
    color=" "
    def move(self):
        print("Животное %s начал идти"%(self.name))



animal_1 = Animals()
animal_2 = Animals()


animal_1.name = "Майя"
animal_2.name = "Рада"


animal_1.age = 2
animal_2.age = 0.6

animal_1.color = "brown"
animal_2.color = "black"

animal_1.move()
animal_2.move()

print("Имя - %s,возраст - %s,цвет - %s"%(animal_1.name,animal_1.age,animal_1.color))
print("Имя - %s,возраст - %s,цвет - %s"%(animal_2.name,animal_2.age,animal_2.color))


        

