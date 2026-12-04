from tkinter import*
from tkinter import messagebox
root = Tk()
root.title("Опрос")
root.geometry("700x500+200+200")
def show_info():
    messagebox.showinfo("Info",entry.get()+entry_1.get())

def deleted():
    entry.delete(0,last=END)
    entry_1.delete(0,last=END)
entry=Entry(bg="white",
            width=80)
entry.place(x=250,y=150)

btn=Button(fg="black",
           text="Очистить",
           font="Arual 10",
           command=deleted)
btn.place(x=250,y=260)

entry_1=Entry(bg="white",
              width=80)
entry_1.place(x=250,y=200)

btn_1=Button(fg="black",
             text="Получить",
             font="Arual 10",
             command=show_info)
btn_1.place(x=320,y=260)

label=Label(text="Your Name",
            font="Arual 10")
label.place(x=150,y=150)

label_1=Label(text="Your Surname",
              font="Arual 10")
label_1.place(x=150,y=200)

root.mainloop()

