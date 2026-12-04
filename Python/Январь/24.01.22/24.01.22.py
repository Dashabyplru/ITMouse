favoriteLessons = ['Алгебра','Русский язык','Химия','Физика']
unlovedLessons = ['Геометрия','МХК','История Беларуси','Всемирная история']
lessons = favoriteLessons + unlovedLessons
print(lessons)


clothesList = ['Майка','Джинсы','Свитер','Свитшот','Худи','Безрукавка','Кофта','Брюки','Платье','Куртка','Шляпа']
print(clothesList)
del clothesList [3]
del clothesList [5]
clothesList.insert(3,"РУБАХА")
clothesList.insert(5,"РУБАХА")
print(clothesList)
clothesList.remove("РУБАХА")
print(clothesList)
newList = []
newList.append(clothesList.pop(1))
newList.append(clothesList.pop(4))
newList.append(clothesList.pop(7))
print(newList)
print(clothesList)










