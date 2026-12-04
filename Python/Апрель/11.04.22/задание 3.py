from tkinter import*
root = Tk()
root.geometry("490x490")

def deleted():
    entry.delete(0,last=END)

def add():
    text=entry_1.get()
    entry.insert(0,text)
    
entry=Entry(bg="white",
            font="Arual 15")
entry.place(x=250,y=150,width=190,height=30)

entry_1=Entry(bg="white",
              font="Arual 15")
entry_1.place(x=250,y=200,width=190,height=30)

btn=Button(fg="black",
           text="Очистить",
           font="Arual 15",
           command=deleted)
btn.place(x=450,y=150,width=90,height=30)

btn_1=Button(fg="black",
             text="Вставить",
             command=add,
             font="Arual 15")
btn_1.place(x=450,y=200,width=90,height=30)
