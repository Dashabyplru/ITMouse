from tkinter import*
import sqlite3
from sqlite3 import IntegrityError, OperationalError
from tkinter.filedialog import askopenfilename
from PIL import ImageTk, Image
import os
import random
root=Tk()
root.geometry("900x400")
root.title("Registration")
f=Frame(bg="white")
f.place(width=550,height=400,x=0,y=0)
f_1=Frame(bg="green")
f_1.place(width=350,height=400,x=550,y=0)
conn = sqlite3.connect("DB/table.db")
cur = conn.cursor()
cur.execute('''CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY AUTOINCREMENT,
                                                name TEXT,
                                                username TEXT,
                                                password TEXT,
                                                avatar TEXT);''')

cur.execute('''CREATE TABLE IF NOT EXISTS courses(id INTEGER PRIMARY KEY AUTOINCREMENT,
                                                idUser TEXT,
                                                courses TEXT,
                                                percentage TEXT);''')

cur.execute('''CREATE TABLE IF NOT EXISTS friends(id INTEGER PRIMARY KEY AUTOINCREMENT,
                                                idUser TEXT,
                                                name TEXT,
                                                username TEXT,
                                                password TEXT,
                                                status TEXT,
                                                avatar TEXT);''')

image=None
myImg=None
entry_2=None
entry_1=None
entry=None
image_1=None
myImg_1=None
image_2=None
myImg_2=None
myImg_5=None
def destroy():
    root.destroy()


def exits(bind):
    top=Toplevel(root,bg="green")
    top.geometry("320x150")
    label=Label(top,
                text="Вы уверены что хотите покинуть приложение?",
                bg="green",
                font="Arial 11")
    label.place(x=0,y=0)
    btn=Button(top,
               text="OK",
               bg="white",
               font="Arial 11",
               command=destroy)
    btn.place(x=0,y=60)
    btn_1=Button(top,
               text="CLOSE",
               bg="white",
               font="Arial 11")
    btn_1.place(x=150,y=60)
    top.grab_set()


def click(bind):
    filepath=askopenfilename(filetypes=[("Файлы формата PNG","*.png"),("","*.*")])
    image=Image.open(filepath)
    myImg=ImageTk.PhotoImage(image)
    d=os.path.abspath(filepath)
    try:
        cur.execute(f'''UPDATE users SET avatar="{d}" where username="{entry_1.get()}"''')
        conn.commit()
    except IntegrityError:
        print("Проверка внешнего ключа не удалась")
    except OperationalError:
        print("База данных закрыта")
        label.config(image=myImg)
        label_1.config(image=myImg)
    
def deiconify(bind):
    root.deiconify()
    
def register():
    global entry_2
    global entry_1
    global entry
    status=["Online","Offline"]
    st=random.choice(status)
    user=(entry.get(),entry_1.get(),entry_2.get(),picture)
    print(user)
    try:
        cur.execute(f'''SELECT username from users where name="{entry.get()}"''')
        a=cur.fetchone()
        print(a)
        if a==None:
            top=Toplevel(root,bg="green")
            top.geometry("200x200")
            label=Label(top,text="YOU WERE SUCCESSFULLY REGISTERED",font="Arial 10")
            label.pack(expand=1)
            top.grab_set()
            try:
                cur.execute('''INSERT INTO users(name,username,password,avatar) VALUES(?,?,?,?);''',user)
                cur.execute(f'''SELECT id from users where username="{entry.get}"''')
                d=cur.fetchone()
                user_1=(d[0],entry.get(),entry_1.get(),entry_2.get(),st,picture)
                cur.execute('''INSERT INTO friends(idUser,name,username,password,status,avatar) VALUES(?,?,?,?,?,?);''',user_1)
                conn.commit()
            except IntegrityError:
                print("Проверка внешнего ключа не удалась")
            except OperationalError:
                print("База данных закрыта")
        elif a!=None:
            if a[0]==entry_1.get():
                top=Toplevel(root,bg="green")
                top.geometry("200x200")
                label=Label(top,text="USER WITH THIS USERNAME OR EMAIL EXISTS",font="Arial 10")
                label.pack(expand=1)
                top.grab_set()
    except IntegrityError:
        print("Проверка внешнего ключа не удалась")
    except OperationalError:
        print("База данных закрыта")

def registerNow():
    global image
    global myImg
    global picture
    global entry_2
    global entry_1
    global entry
    top=Toplevel(root,bg="green")
    top.geometry("500x400")
    top.grab_set()
    entry=Entry(top,
            fg="black",
            font="Aharoni 10")
    entry.insert(0,"NAME!")
    entry.place(width=140,height=60,x=0,y=20)
    entry_1=Entry(top,
            fg="black",
            font="Aharoni 10")
    entry_1.insert(0,"USERNAME")
    entry_1.place(width=140,height=60,x=0,y=100)
    entry_2=Entry(top,
            fg="black",
            font="Aharoni 10")
    entry_2.insert(0,"PASSWORD")
    entry_2.place(width=100,height=60,x=0,y=180)
    picture="Img//Red Car.png"
    image=Image.open(picture)
    myImg=ImageTk.PhotoImage(image)
    label=Label(top,
                bg="green",
                image=myImg)
    label.bind('<Button-1>',click)
    label.place(x=300,y=200)
    btn=Button(top,
               text="REGISTER",
               font="Aharoni 15",
               bg="green",
               command=register)
    btn.place(width=200,height=60,x=0,y=260)

def login():
    global image
    global myImg
    global picture
    global image_1
    global myImg_1
    global picture_1
    global image_2
    global myImg_2
    global picture_2
    global image_3
    global myImg_3
    global picture_3
    global image_4
    global myImg_4
    global picture_4
    global myImg_5
    try:
        cur.execute(f'''SELECT username from users where password="{entry_1.get()}"''')
        a=cur.fetchone()
        print(a)
        if a==None:
            top=Toplevel(root,bg="green")
            top.geometry("200x200")
            label=Label(top,text="USER WITH THIS USERNAME OR NAME NOT EXISTS",font="Arial 10")
            label.pack(expand=1)
            top.grab_set()
        if a!=None:
            if a[0]!=entry.get():
                print("HI")
                top=Toplevel(root,bg="green")
                top.geometry("200x200")
                label=Label(top,text="CHECK THE ENTERED DATA",font="Arial 10")
                label.pack(expand=1)
                top.grab_set()
            if a[0]==entry.get():
                print('NO')
                ad=['VBA','c#','c++','JavaScript','Java','Python','R','Go','PHP','C','HTML/CSS','SQL','TypeScript','Kotlin',
                    'Apex','Groovy','Elixir','Swift']
                course=random.choice(ad)
                per=['45','86','39','55','21','25','58','96','37','49','72','69']
                percent=random.choice(per)
                cur.execute(f'''SELECT id for users where password="{entry_1.get()}"''')
                b=cur.fetchone()
                user=(b[0],course,percent)
                try:
                    cur.execute('''INSERT INTO courses(idUser,courses,percentage) VALUES(?,?,?);''',user)
                    conn.commit()
                except IntegrityError:
                    print("Проверка внешнего ключа не удалась")
                except OperationalError:
                    print("База данных закрыта")
                top=Toplevel(root,bg="green")
                top.geometry("1000x600")
                f=Frame(top,bg="black")
                f.place(width=1000,height=60,x=0,y=0)
                f_1=Frame(top,bg="white")
                f_1.place(width=1000,height=540,x=0,y=60)
                f_2=Frame(f_1,bg="purple")
                f_2.place(width=250,height=150,x=380,y=35)
                f_3=Frame(f_1,bg="blue")
                f_3.place(width=250,height=150,x=380,y=205)
                f_4=Frame(f_1,bg="pink")
                f_4.place(width=250,height=150,x=380,y=375)
                cur.execute(f'''SELECT avatar from users where password="{entry_1.get()}"''')
                a=cur.fetchone()
                image_5=Image.open(a[0])
                myImg_5=ImageTk.PhotoImage(image_5)
                lb_5=Label(f,image=myImg_5,bg="black")
                lb_5.place(relx=0.93,rely=0)
                picture="Img//Выход.gif"
                image=Image.open(picture)
                myImg=ImageTk.PhotoImage(image)
                lb=Label(f,image=myImg,bg="black")
                lb.bind('<Button-1>',exits)
                lb.grid(column=1,row=0)
                picture_1="Img//СМС.gif"
                image_1=Image.open(picture_1)
                myImg_1=ImageTk.PhotoImage(image_1)
                lb_1=Label(f,image=myImg_1,bg="black")
                lb_1.grid(column=7,row=0)
                picture_2="Img//Настройки.gif"
                image_2=Image.open(picture_2)
                myImg_2=ImageTk.PhotoImage(image_2)
                lb_2=Label(f,image=myImg_2,bg="black")
                lb_2.grid(column=8,row=0)
                picture_3="Img//Иконка.gif"
                image_3=Image.open(picture_3)
                myImg_3=ImageTk.PhotoImage(image_3)
                lb_3=Label(f,image=myImg_3,bg="black")
                lb_3.bind('<Button-1>',deiconify)
                lb_3.grid(column=9,row=0)
                picture_4="Img//Поделиться.gif"
                image_4=Image.open(picture_4)
                myImg_4=ImageTk.PhotoImage(image_4)
                lb_4=Label(f,image=myImg_4,bg="black")
                lb_4.grid(column=10,row=0)
                label=Label(f_1,text="WELCOME, %s"%(entry.get()),
                            font="Arial 12",
                            bg="white")
                label.place(x=10,y=10)
                label_1=Label(f_1,image=myImg_5,bg="white")
                label_1.bind('<Button-1>',click)
                label_1.place(x=30,y=30)
                label_2=Label(f_1,text=entry.get(),bg="white",font="Arial 12")
                label_2.place(x=30,y=100)
                label_3=Label(f_1,text=entry.get()+"@gmail.com",bg="white",font="Arial 10")
                label_3.place(x=20,y=130)
                label_4=Label(f_1,text="YOUR COURSES",font="Arial 12",bg="white")
                label_4.place(x=380,y=10)
                lbl=Label(f_2,text=course,bg="purple",font="Arial 15",fg="white")
                lbl.place(x=0,y=0)
                lbl_1=Label(f_2,text=percent+" %",bg="purple",font="Arial 15",fg="white")
                lbl_1.place(x=0,y=45)
                top.grab_set()
    except IntegrityError:
        print("Проверка внешнего ключа не удалась")
    except OperationalError:
        print("База данных закрыта")    
    

    
label=Label(f,text="Login",font="Aharoni 20",bg="white")
label.place(width=150,height=50,x=0,y=0)

entry=Entry(f,
            fg="black",
            font="Aharoni 10")
entry.insert(0,"USERNAME")
entry.place(width=800,height=60,x=0,y=60)

entry_1=Entry(f,
            fg="black",
            font="Aharoni 10")
entry_1.insert(0,"PASSWORD")
entry_1.place(width=800,height=60,x=0,y=140)

btn=Button(f,
           text="LOGIN",
            fg="white",
            bg="green",
           activebackground="green",
            font="Aharoni 10",
           command=login)
btn.place(width=150,height=60,x=0,y=240)

label=Label(f_1,text="Sign up Now",font="Aharoni 20",bg="green",fg="white")
label.place(width=150,height=50,x=140,y=30)

btn=Button(f_1,
           text="REGISTER NOW",
            fg="white",
            bg="green",
           activebackground="green",
            font="Aharoni 10",
           command=registerNow)
btn.place(width=150,height=60,x=150,y=240)











