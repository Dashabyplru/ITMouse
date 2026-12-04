import random
class Players:
    name=" "
    def question(self):
        question=int(input("Введите ваше число %s:"%(self.name)))
        return question

number=random.randrange(0,10)
Play=[ ]
col=int(input("Сколько вас будет играть? "))
for i in(1,col+1):
    pl=Players()
    pl.name=input("Представьтесь %s игрок: "%(1))
    Play.append(pl)
a=True
while a:
    for i in Play:
        answer=i.question()
        if answer==number:
            print("Победа!! :)")
            a=False




            
    
            
            
            
        
