dictionary = {'слон':'elephant','телефон':'telephone','планшет':'laptop','школа':'school','еда':'food',
              'супермаркет':'supermarket','животное':'animal','друг':'friend','празднование':'celebration',
              'концерт':'concert','музыка':'music','учитель':'teacher'}
dalshe ='Да'
while dalshe=='Да':
 human = input("Какое слово вы хотите перевести с английского? ")
 for i in list(dictionary):
   if dictionary[i] == human:
     print("Перевод слова "+human+"-"+i)
 dalshe=input("Хотите продолжить поиск?")
 if dalshe == 'Нет': 
     break

