from tkinter import*
root=Tk()
root.geometry("700x300")
root.config(bg="#259080")

def add():
    a=entry.get()
    lang_listbox.insert(END,a)

def delete():
    d=lang_listbox.curselection()
    print(d)
    lang_listbox.delete(d[0])

entry=Entry(bg="white",
            width=35)
entry.place(x=50,y=50,height=25)

btn=Button(text="Дoбавить",
           font="Arial 13",
           bg="white",
           width=35,
           command=add)
btn.place(x=300,y=50)

lang_listbox=Listbox(width=60)
lang_listbox.place(x=50,y=80)

btn_1=Button(text="Удалить",
             font="Arial 13",
             bg="white",
             width=35,
             command=delete)
btn_1.place(x=300,y=245)

