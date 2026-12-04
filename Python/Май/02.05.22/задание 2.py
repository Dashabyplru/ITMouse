from tkinter import*
from functools import partial
root=Tk()
root.geometry("1000x800")
textRB=IntVar()
textCB=IntVar()
def obmen(slovo,slovo_1):
    a=textRB.get()
    b=textCB.get()
    if a==1:
        label.config(text="Выбран %s"%slovo_1)
    if b==1:
        label.config(text="Выбран %s"%slovo)
    if a==1 and b==1:
        label.config(text="Выбран %s,%s"%(slovo,slovo_1))
    if a==0 and b==0:
        label.config(text=" ")

cb=Checkbutton(text="Python",
               variable=textRB,
               bg="white",
               font="Arial 13",
               activebackground="white",
               command=partial(obmen,"C#","Python"))
cb.place(x=200,y=250)
               
cb_1=Checkbutton(text="C#",
               variable=textCB,
               bg="white",
               font="Arial 13",
               activebackground="white",
                command=partial(obmen,"C#","Python"))
cb_1.place(x=200,y=300)

label=Label(bg="white",
            font="Arial 13",
            text=" ",
            activebackground="white")
label.place(x=200,y=450)
