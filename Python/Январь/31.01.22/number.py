number = int(input("Введите число(кроме 10-15) "))
if number==10:
  print("Bы ввели число " + number)
elif number==15:
  print("Ваше число равно " + number)
elif number<10:
  print("Вы ввели маленькое число")
elif number>15:
  print("Вы ввели большое число")
