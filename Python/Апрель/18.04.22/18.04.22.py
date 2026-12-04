from tkinter import*
from tkinter import messagebox
root=Tk()
root.geometry("490x490")

def click(text):
    messagebox.showinfo("Сообщение","Была нажата кнопка {0}".format(text))
    
btn=Button(background="black",
           foreground="white",
           font="Arial 15",
           text="1",
           command=lambda: click("1"))
btn.grid(column=1,row=0)

btn_1=Button(background="black",
           foreground="white",
           font="Arial 15",
             text="2",
           command=lambda: click("2"))
btn_1.grid(column=2,row=1)

btn_2=Button(background="black",
           foreground="white",
           font="Arial 15",
           text="3",
           command=lambda: click("3"))
btn_2.grid(column=3,row=2)

btn=Button(background="black",
           foreground="white",
           font="Arial 15",
           text="4",
           command=lambda: click("4"))
btn.grid(column=4,row=3)



