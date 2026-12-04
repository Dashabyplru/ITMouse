from tkinter import*
import sqlite3
from sqlite3 import IntegrityError, OperationalError
from tkinter.filedialog import askopenfilename
from PIL import ImageTk, Image
import os
root=Tk()
root.geometry("1500x900")
root.title("Registration")
f=Frame(bg="white")
f.place(width=750,height=900,x=0,y=0)
f_1=Frame(bg="#3466ff")
f_1.place(width=750,height=900,x=750,y=0)
conn = sqlite3.connect("DB/data.db")
cur = conn.cursor()
cur.execute('''CREATE TABLE IF NOT EXISTS users(userid INTEGER PRIMARY KEY AUTOINCREMENT,
                                                username TEXT,
                                                email TEXT,
                                                password TEXT,
                                                path TEXT);''')
a="Img\\серая звезда.gif"
b="Img\\желтая звезда.gif"
image_2=Image.open(a)
myImg_2=ImageTk.PhotoImage(image_2)
image_3=Image.open(b)
myImg_3=ImageTk.PhotoImage(image_3)
lbs=[]
def yellow(event,i):
    global myImg_3
    global lb
    lb.config(image=myImg_3)
    
def grey(event,i):
    global myImg_2
    global lb
    lb.config(image=myImg_2)
    
def yellow(event):
    global myImg_3
    label_5.config(image=myImg_3)
    
def grey(event):
    global myImg_2
    label_5.config(image=myImg_2)

def click_1(event,i):
    global lb
    global myImg_3
    lb.config(image=myImg_3)
    
lb=None
def ozenka(event):
    global myImg_3
    top=Toplevel(root,bg="#3466ff")
    top.geometry("300x150")
    lb_1=Label(top,text="Оцените приложение :)",bg="#3466ff",font="Arial 15")
    lb_1.grid(column=1,row=0,columnspan=3)
    for i in range(5):
        lb=Label(top,image=myImg_2)
        lb.grid(column=i,row=1)
        lbs.append(lb)
        lbs[i].bind('<Button-1>',func=lambda event,i=i: click_1(i))
        lbs[i].bind('<Leave>',func=lambda event,i=i: grey(i))
        lbs[i].bind('<Enter>',func=lambda event,i=i: yellow(i))
        print(lbs)
    top.grab_set()
    

label_5=Label(f,bg="#3466ff",image=myImg_2)
label_5.place(relx=0.6,rely=0.7)
label_5.bind('<Enter>',yellow)
label_5.bind('<Leave>',grey)
label_5.bind('<Button-1>',ozenka)
image=None
myImg=None

def click(bind):
    filepath=askopenfilename(filetypes=[("Файлы формата PNG","*.png"),("","*.*")])
    image=Image.open(filepath)
    myImg=ImageTk.PhotoImage(image)
    picture=os.path.abspath(filepath)
    try:
        cur.execute(f'''UPDATE users SET path ="{picture}" where username="{entry.get()}"''')
        conn.commit()
    except IntegrityError:
        print("Проверка внешнего ключа не удалась")
    except OperationalError:
        print("База данных закрыта")
        label.config(image=myImg)

        
picture="Img//avatar.png"
def register():
    print("Зашло!")
    user=(entry_2.get(),entry_3.get(),entry_4.get(),picture)
    try:
        cur.execute(f'''SELECT username from users where email="{entry_3.get()}"''')
        a=cur.fetchone()
        print(a)
        if entry_4.get()!=entry_5.get():
            top=Toplevel(root,bg="#3466ff")
            top.geometry("200x200")
            label=Label(top,text="CHECK THE ENTERED DATA",font="Arial 10")
            label.pack(expand=1)
            top.grab_set()
        if a==None and entry_4.get()==entry_5.get():
            top=Toplevel(root,bg="#3466ff")
            top.geometry("200x200")
            label=Label(top,text="YOU WERE SUCCESSFULLY REGISTERED",font="Arial 10")
            label.pack(expand=1)
            top.grab_set()
            try:
                cur.execute('''INSERT INTO users(username,email,password,path) VALUES(?,?,?,?);''',user)
                conn.commit()
            except IntegrityError:
                print("Проверка внешнего ключа не удалась")
            except OperationalError:
                print("База данных закрыта")
        elif a!=None:
            if a[0]==entry_2.get() and entry_4.get()==entry_5.get():
                top=Toplevel(root,bg="#3466ff")
                top.geometry("200x200")
                label=Label(top,text="USER WITH THIS USERNAME OR EMAIL EXISTS",font="Arial 10")
                label.pack(expand=1)
                top.grab_set()
    except IntegrityError:
        print("Проверка внешнего ключа не удалась")
    except OperationalError:
        print("База данных закрыта")

def login():
    global image
    global myImg
    global picture
    try:
        cur.execute(f'''SELECT username from users where email="{entry_3.get()}"''')
        a=cur.fetchone()
        if a==None:
            top=Toplevel(root,bg="#3466ff")
            top.geometry("200x200")
            label=Label(top,text="USER WITH THIS USERNAME OR EMAIL EXISTS",font="Arial 10")
            label.pack(expand=1)
            top.grab_set()
        if a!=None:
            if a[0]!=entry.get():
                top=Toplevel(root,bg="#3466ff")
                top.geometry("200x200")
                label=Label(top,text="CHECK THE ENTERED DATA",font="Arial 10")
                label.pack(expand=1)
                top.grab_set()
            if a[0]==entry.get():
                top=Toplevel(root,bg="#3466ff")
                top.geometry("500x500")
                cur.execute(f'''SELECT path from users where username="{entry.get()}"''')
                d=cur.fetchone()
                print(d)
                image=Image.open(d[0])
                myImg=ImageTk.PhotoImage(image)
                label_1=Label(top,
                              bg="#3466ff",
                              foreground="white",
                              text="Hello,%s !"%(entry.get()),
                              font="Arial 15")
                label_1.pack(side=TOP)
                label=Label(top,
                            bg="#3466ff",
                            image=myImg)
                label.bind('<Button-1>',click)
                label.pack(expand=1)
                top.grab_set()
    except IntegrityError:
        print("Проверка внешнего ключа не удалась")
    except OperationalError:
        print("База данных закрыта")
    
                    
label=Label(f,
            text="LOGIN TO ACCOUNT",
            font="Arial 15",
            fg="white",
            bg="#3466ff")
label.place(width=700,height=130,x=0,y=0)

label_1=Label(f_1,
              bg="#3466ff",
              text="OR REGISTER ACCOUNT WHEN NOT HAVE YET",
              font="Arial 15",
              fg="white")
label_1.place(width=700,height=130,x=0,y=0)

entry=Entry(f,
            fg="black",
            font="Arial 10")
entry.insert(0,"USERNAME")
entry.place(width=550,height=80,x=100,y=250)

entry_1=Entry(f,
            fg="black",
            font="Arial 10")
entry_1.insert(0,"PASSWORD")
entry_1.place(width=550,height=80,x=100,y=350)

entry_2=Entry(f_1,
            fg="black",
            font="Arial 10")
entry_2.insert(0,"USERNAME")
entry_2.place(width=550,height=80,x=100,y=150)

entry_3=Entry(f_1,
            fg="black",
            font="Arial 10")
entry_3.insert(0,"EMAIL")
entry_3.place(width=550,height=80,x=100,y=250)

entry_4=Entry(f_1,
            fg="black",
            font="Arial 10")
entry_4.insert(0,"PASSWORD")
entry_4.place(width=550,height=80,x=100,y=350)

entry_5=Entry(f_1,
            fg="black",
            font="Arial 10")
entry_5.insert(0,"PASSWORD RE-TYPE")
entry_5.place(width=550,height=80,x=100,y=450)

btn=Button(f,
           text="LOGIN",
            fg="black",
            bg="#3466ff",
           activebackground="#574eff",
            font="Arial 10",
           command=login)
btn.place(width=550,height=80,x=100,y=450)

btn_1=Button(f_1,
           text="REGISTER",
            fg="black",
            bg="#3466ff",
             activebackground="#574eff",
            font="Arial 10",
            command=register)
btn_1.place(width=550,height=80,x=100,y=550)





