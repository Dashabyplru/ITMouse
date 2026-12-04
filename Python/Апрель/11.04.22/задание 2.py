from tkinter import*
root = Tk()
root.geometry("490x490")
word=" "
label=Label(text=word,
            font="Arial 20")
label.place(x=250,y=200)

def LABEL():
    word="Красный"
    label.config(text=word)
    btn.config(text="#ff0000")
def LABEL_1():
    word="Оранжевый"
    label.config(text=word)
    btn_1.config(text="#ff7d00")
def LABEL_2():
    word="Желтый"
    label.config(text=word)
    btn_2.config(text="#ffff00")
def LABEL_3():
    word="Зеленый"
    label.config(text=word)
    btn_3.config(text="#00ff00")
    
def LABEL_4():
    word="Голубой"
    label.config(text=word)
    btn_4.config(text="#007dff")
def LABEL_5():
    word="Синий",
    label.config(text=word)
    btn_5.config(text="#0000ff")

def LABEL_6():
    word="Фиолетовый"
    label.config(text=word)
    btn_6.config(text="#7d00ff")

   
btn=Button(background="#ff0000",
           foreground="white",
           height=10,
           width=10,
           command=LABEL)
btn.grid(column=0,row=0,pady=350)

btn_1=Button(background="#ff7d00",
           foreground="white",
           height=10,
           width=10,
           command=LABEL_1)
btn_1.grid(column=1,row=0,pady=350)

btn_2=Button(background="#ffff00",
           foreground="white",
           height=10,
           width=10,
           command=LABEL_2)
btn_2.grid(column=2,row=0,pady=350)

btn_3=Button(background="#00ff00",
           foreground="white",
           height=10,
           width=10,
           command=LABEL_3)
btn_3.grid(column=3,row=0,pady=350)

btn_4=Button(background="#007dff",
           foreground="white",
           height=10,
           width=10,
           command=LABEL_4)
btn_4.grid(column=4,row=0,pady=350)

btn_5=Button(background="#0000ff",
           foreground="white",
           height=10,
           command=LABEL_5,
           width=10)
btn_5.grid(column=5,row=0,pady=350)

btn_6=Button(background="#7d00ff",
           foreground="white",
           height=10,
           width=10,
           command=LABEL_6)
btn_6.grid(column=6,row=0,pady=350)

root.mainloop()
