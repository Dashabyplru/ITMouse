class Animals:
    word=" "
    def move(self):
        print("Питомец %s пошел!"%self.cat_animalName)
    def say(self):
        print("Питомец %s поговорил с нами!"%self.cow_animalName)
    def eat_food(self):
        print("Питомец %s поел!"%self.dog_animalName)
    def __init__(self,animalName):
        self.cat_animalName=animalName
        self.cow_animalName=animalName
        self.dog_animalName=animalName


class Cat(Animals):
    def catch_mice(self):
        print("Питомец %s ловит мышей!"%self.cat_animalName)
    
Masya=Cat("Мася")
Masya.move()
Masya.catch_mice()


class Cow(Animals):
    def give_milk(self):
        print("Питомец %s пдал вам молоко!"%self.cow_animalName)
            
Rada=Cow("Рада")
Rada.say()
Rada.give_milk()


class Dog(Animals):
    def defend_house(self):
        print("Питомец %s защищает ваш дом!"%self.dog_animalName)

Dusya=Dog("Дуся")
Dusya.eat_food()
Dusya.defend_house()
