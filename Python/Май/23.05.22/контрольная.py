import tkinter as tk
from tkinter import ttk
from tkinter import messagebox
root=tk.Tk()
root.geometry("500x300")

def dobavit():
    c=("Модель - ",entry_1.get(),"Производитель - ",entry_2.get(),"Дата поступления на склад - ",entry_3.get())
    a=combo.get()
    if entry_1.get()=="" or entry_2.get()=="" or entry_3.get()=="":
        messagebox.showinfo("Error","У вас не заполнены все поля")   
    else:
        d=open(a+".txt","w")
        d.write(str(c))
        d.close()

        
labelTop =tk.Label(root,
                    text="Категория")
labelTop.grid(column=0,row=0)
combo=ttk.Combobox(root,
                   value=["Телефоны","Ноутбуки","Холодильники","Утюги",
                          "Стиральные машины"])
combo.grid(column=1,row=0)
a=combo.current()


labelTop_1 =tk.Label(root,
                    text="Модель")
labelTop_1.grid(column=0,row=1)
entry_1 = tk.Entry()
entry_1.grid(column=1,row=1)
                   
labelTop_2 =tk.Label(root,
                    text="Производитель")
labelTop_2.grid(column=0,row=2)
entry_2 = tk.Entry()
entry_2.grid(column=1,row=2)

labelTop_3 =tk.Label(root,
                    text="Дата поступления на склад")
labelTop_3.grid(column=0,row=3)
entry_3 = tk.Entry()
entry_3.grid(column=1,row=3)
 
btn=tk.Button(text="Добавить",
              background="white",
              font="Arial 13",
              command=dobavit)
btn.grid(column=2,row=3)


