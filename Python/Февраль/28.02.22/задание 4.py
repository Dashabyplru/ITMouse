class Human:
    name=" "
    surname=" "
    hairColor=" "
    age=0
    def description(self):
        print("Вас зовут - %s,ваша фамилия - %s,ваш цвет волос - %s,ваш возраст - %s"%(self.name,self.surname,self.hairColor,self.age))

        
human_1=Human()
human_2=Human()
human_3=Human()

human_1.name="Дарья"
human_2.name="Иван"
human_3.name="Сергей"

human_1.surname="Мокрова"
human_2.surname="Малышкин"
human_3.surname="Мархель"

human_1.hairColor="Бордовый"
human_2.hairColor="Белый"
human_3.hairColor="Черный"

human_1.age=12
human_2.age=14
human_3.age=40

human_1.description()
human_2.description()
human_3.description()
