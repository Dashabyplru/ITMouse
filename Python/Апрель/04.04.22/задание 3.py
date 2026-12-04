from tkinter import*
root = Tk()
root.geometry("490x490")

def click():
    btn.config(text="#ff0000")
    root.title("Красный")

def click_1():
    btn_1.config(text="#ff7d00")
    root.title("Оранжевый")

def click_2():
    btn_2.config(text="#ffff00")
    root.title("Желтый")

def click_3():
    btn_3.config(text="#00ff00")
    root.title("Зеленый")

def click_4():
    btn_4.config(text="#007dff")
    root.title("Голубой")

def click_5():
    btn_5.config(text="#0000ff")
    root.title("Синий")

def click_6():
    btn_6.config(text="#7d00ff")
    root.title("Фиолетовый")

    
btn=Button(background="#ff0000",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click)

btn_1=Button(background="#ff7d00",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click_1)

btn_2=Button(background="#ffff00",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click_2)

btn_3=Button(background="#00ff00",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click_3)

btn_4=Button(background="#007dff",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click_4)

btn_5=Button(background="#0000ff",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click_5)

btn_6=Button(background="#7d00ff",
           foreground="white",
           pady="20",
           padx="245",
           font="10",
           command=click_6)

btn.pack()
btn_1.pack()
btn_2.pack()
btn_3.pack()
btn_4.pack()
btn_5.pack()
btn_6.pack()
root.mainloop()
