from tkinter import*
from functools import partial
root=Tk()
root.geometry("1000x800")
textRB=IntVar()
def obmen(slovo):
    label.config(text="Выбран "+slovo)
    
rb=Radiobutton(text="Python",
               variable=textRB,
               bg="white",
               value=1,
               font="Arial 13",
               activebackground="white",
               command=partial(obmen,"Python"))
rb.place(x=200,y=250)
               
rb_1=Radiobutton(text="C#",
               variable=textRB,
               bg="white",
               value=2,
               font="Arial 13",
               activebackground="white",
                command=partial(obmen,"C#"))
rb_1.place(x=200,y=280)

rb_2=Radiobutton(text="Java",
               variable=textRB,
               bg="white",
               value=3,
               font="Arial 13",
               activebackground="white",
                command=partial(obmen,"Java"))
rb_2.place(x=200,y=310)

rb_3=Radiobutton(text="CodeCombat",
               variable=textRB,
               bg="white",
               value=4,
               font="Arial 13",
               activebackground="white",
                 command=partial(obmen,"CodeCombat"))
rb_3.place(x=200,y=340)
               
rb_4=Radiobutton(text="GDevelop",
               variable=textRB,
               bg="white",
               value=5,
               font="Arial 13",
               activebackground="white",
                 command=partial(obmen,"GDevelop"))
rb_4.place(x=200,y=370)

rb_5=Radiobutton(text="Scratch",
               variable=textRB,
               bg="white",
               value=6,
               font="Arial 13",
               activebackground="white",
               command=partial(obmen,"Scratch"))
rb_5.place(x=200,y=400)
label=Label(bg="white",
            font="Arial 13",
            text=" ",
            activebackground="white")
label.place(x=200,y=450)
