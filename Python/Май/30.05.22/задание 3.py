import sqlite3
from sqlite3 import IntegrityError, OperationalError
from tkinter import*
from tkinter import ttk
root=Tk()
root.geometry("250x150")

conn = sqlite3.connect("DB/animals.db")
cur = conn.cursor()
cur.execute('''CREATE TABLE IF NOT EXISTS animal(animalid INT PRIMARY KEY,
                                                name TEXT,
                                                description TEXT);''')
def click(event):
    d=cb.get()
    print(d)
    cur.execute(f'''SELECT description from animal where name = "{d}"''')
    a=cur.fetchone()
    label_1.config(text=a)
    
try:
    cur.execute('''INSERT INTO animal(animalid,name,description) VALUES('0001','Крокодил','Имеет острые зубы'),('0002','Жираф','Имеет длинную шею'),
                    ('0003','Бегемот','Очень неповоротлив');''')
    conn.commit()
except IntegrityError:
    print("Проверка внешнего ключа не удалась")
except OperationalError:
    print("База данных закрыта")

cur.execute('''SELECT name from animal''')
a=cur.fetchall()
print(a)


   
label=Label(text="Выберите животное")
label.place(x=10,y=0)
cb=ttk.Combobox(root,
                values=a)
cb.bind("<<ComboboxSelected>>",click)
cb.place(x=20,y=20)
label_1=Label(text=" ")
label_1.place(x=10,y=45)
