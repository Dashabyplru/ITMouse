questions={1:input('Имя '),2:input('Фамилия '),3:input('Друг или подруга '),
           4:input('Город '),5:input('Возраст '),6:input('Страна '),7:input('Работа ')}
def baza(questions):
 keys={1:questions[1],2:questions[2],3:questions[3],4:questions[4],5:str(questions[5]),6:questions[6],7:questions[7]}
dalshe=input("Хотите продолжить заполнять базу?")
dalshe ='Да'
while dalshe=='Да':
    print("В вашей базе 1")
    questions={1:input('Имя '),2:input('Фамилия '),3:input('Имя друга или подруги '),4:input('Город '),5:int(input('Возраст ')),6:input('Страна '),7:input('Работа ')}
    def baza(questions):
        keys={1:questions[1],2:questions[2],3:questions[3],4:questions[4],5:str(questions[5]),6:questions[6],7:questions[7]}
    dalshe=input("Хотите продолжить заполнять базу?")
    if dalshe == 'Нет': 
          break
    
