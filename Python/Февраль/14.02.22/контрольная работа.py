import time
count=1
questions={1:input('Как вас зовут? '),2:input('Какая у вас фамилия? '),3:input('Как зовут вашего друга или подругу? '),
           4:input('В каком городе вы живете? '),5:input('Какой у вас возраст? '),6:input('Какое у вас хобби? '),7:input('Гду вы учитесь или работаете? '),
           8:input('Какое у вас домашнее животное? ')}
while True:
    print(questions[0+count])
    time.sleep(3)
    count=count+1
    break
keys={1:questions[1],2:questions[2],3:questions[3],4:questions[4],5:str(questions[5]),6:questions[6],7:questions[7],8:questions[8]}
print("Вас зовут "+keys[1]+",ваша фамилия "+keys[2]+",вашего друга или подругу зовут "+keys[3]+",вы живете в "+keys[4]+",у вас возраст "+keys[5]+" лет,у вас хобби "+
      keys[6]+",вы учитесь или работаете в "+keys[7]+",вашим хранитилем дома и членом семьи является ваш(а)"+keys[8])


