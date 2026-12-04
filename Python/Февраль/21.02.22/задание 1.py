def season(a):        
   if a==12 or a==1 or a==2:
     print("Ваше время года-зима")
   if a==3 or a==4 or a==5:
     print("Ваше время года-весна")
   if a==6 or a==7 or a==8:
     print("Ваше время года-лето")
   if a==9 or a==10 or a==1:
     print("Ваше время года-осень")
   return a

a=int(input("Введите месяц его цифрой "))
season(a)

