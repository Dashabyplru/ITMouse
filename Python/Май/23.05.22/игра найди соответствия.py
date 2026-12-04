from tkinter import*
from random import shuffle
from functools import partial
from tkinter import messagebox
tk=Tk()
tk.geometry("500x500")
numbers=["1","1","2","2","3","3","4","4","5","5","6","6","7","7","8","8"]
a=shuffle(numbers)
btns=[]
print(numbers)
def click(btn):
    btn.config(fg="red")
    btns.append(btn)
    a=len(btns)
    if a == 2:
        if btns[0]["text"]!=btns[1]["text"]:
            messagebox.showinfo("Error","Не правильно")
            btns[0].config(fg="white")
            btns[1].config(fg="white")
        btns.clear()
        
 
    
        
        

y=0
for i in range(4):
    for g in range(4):
        btn=Button(font="Arial 10",
                   bg="white",
                   fg="white",
                   text=numbers[y])
        y += 1
        btn.config(command=partial(click,btn))
        btn.grid(column=g,row=i,ipadx=50,ipady=50)
        

