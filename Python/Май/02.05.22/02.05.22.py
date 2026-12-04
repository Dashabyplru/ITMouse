from tkinter import*
root=Tk()
root.geometry("1000x800")
textRB=IntVar()
def calcuation():
    entry_1.delete(0,END)
    a=textRB.get()
    if a==1:
        a=bin(int(entry.get()))
        entry_1.insert(0,a)
    if a==2:
        a=oct(int(entry.get()))
        entry_1.insert(0,a)
    if a==3:
        a=hex(int(entry.get()))
        entry_1.insert(0,a)
        
def press_key(event):
    print("Получилось ",repr(event.char))
    if event.char=="\r":
        calcuation()

    
root.bind("<Key>",press_key)
rb=Radiobutton(text="Двоичная",
               variable=textRB,
               bg="white",
               value=1,
               font="Arial 13",
               activebackground="white")
rb.place(x=200,y=250)
               
rb_1=Radiobutton(text="Восьмеричная",
               variable=textRB,
               bg="white",
               value=2,
               font="Arial 13",
               activebackground="white")
rb_1.place(x=200,y=280)

rb_2=Radiobutton(text="Шестнадцатиричная",
               variable=textRB,
               bg="white",
               value=3,
               font="Arial 13",
               activebackground="white")
rb_2.place(x=200,y=310)

entry=Entry(bg="white",
            width=40)
entry.place(x=500,y=30,height=40)

entry_1=Entry(bg="white",
            font="Arial 13",
            width=40)
entry_1.place(x=500,y=450,height=40)

label_1=Label(bg="white",
              width=70,
              font="Arial 13",
              text="Bыберите систему счисления для перевода числе из десятичной в:")
label_1.place(x=150,y=100)

btn=Button(background="white",
           text="Перевести",
           font="Arial 13",
           command=calcuation)
btn.place(x=500,y=350)


root.mainloop()
