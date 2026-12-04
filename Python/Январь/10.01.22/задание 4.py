import easygui
countPizza = easygui.integerbox(msg = "На сколько человек вы хотите заказать пицц?",lowerbound = 1, upperbound = 3000)
costPizza = 4
orderPizza = countPizza * costPizza
easygui.msgbox(str(orderPizza) + "$. "+"Спасибо за заказ. Ваши пиццы начали готовиться.")



