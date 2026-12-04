electricalAppliances = ["чайник","утюг","тостер","фен","пылесос"]
print(electricalAppliances)
index = int(input("Выберите позицию для вставки нового электро прибора от 1 до x "))
newElectricalAppliances = (input("Какой электроприбор вы хотите вставить? "))
electricalAppliances[index - 1] = newElectricalAppliances
print(electricalAppliances)                           
