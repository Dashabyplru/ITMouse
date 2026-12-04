from tkinter import*

root=Tk()
root.title("Menu")
root.geometry("300x250")

def destroy():
    root.destroy()
    
myMenu=Menu()
fileMenu=Menu(font=("Arial",12))
fileMenu.add_command(label="Куда-то")
fileMenu.add_command(label="Почта")
fileMenu.add_command(label="СМС")

fuleMenu=Menu(font=("Arial",12))
fuleMenu.add_cascade(label="Импорт",menu=fileMenu)
fuleMenu.add_command(label="Выход",command=destroy)

myMenu.add_cascade(label="Файл",menu=fuleMenu)

root.config(menu=myMenu)
root.mainloop()
