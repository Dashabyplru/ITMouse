from tkinter import*
from tkinter import messagebox
root=Tk()
root.config(bg="#d5ffdf")
root.geometry("1900x1100")

frame_top = LabelFrame(text="addition",font="Times 20")
frame_top.place(relwidth=1,relheight=0.15,relx=0,rely=0.01)



def calcuation():
    entry_2.delete(0,END)
    a=int(entry.get())
    b=int(entry_1.get())
    c=a + b
    entry_2.insert(0,c)

def calcuation_1():
    entry_5.delete(0,END)
    a=int(entry_3.get())
    b=int(entry_4.get())
    c=a - b
    entry_5.insert(0,c)

def calcuation_2():
    entry_8.delete(0,END)
    a=int(entry_6.get())
    b=int(entry_7.get())
    c=a * b
    entry_8.insert(0,c)

def calcuation_3():
    entry_11.delete(0,END)
    a=int(entry_9.get())
    b=int(entry_10.get())
    c=a ** b
    entry_11.insert(0,c)
    
def calcuation_4():
    entry_14.delete(0,END)
    a=int(entry_12.get())
    b=int(entry_13.get())
    c=a / b
    if b==0:
        messagebox.showinfo('Ошибка','На ноль делить нельзя!')
    entry_14.insert(0,c)

def calcuation_5():
    entry_17.delete(0,END)
    a=int(entry_15.get())
    b=int(entry_16.get())
    c=a // b
    if b==0:
        messagebox.showinfo('Ошибка','На ноль делить нельзя!')
    entry_17.insert(0,c)

def calcuation_6():
    entry_20.delete(0,END)
    a=int(entry_18.get())
    b=int(entry_19.get())
    c=a % b
    entry_20.insert(0,c)

#1
entry=Entry(frame_top,
            bg="white",
            font="Arial 13")
entry.place(relwidth=0.2,relheight=0.7,relx=0.1,rely=0.05)

label=Label(frame_top,
            text="+",
           font="Arial 13")
label.place(relwidth=0.2,relheight=0.7,relx=0.27,rely=0.05)

entry_1=Entry(frame_top,
              bg="white",
            font="Arial 13")
entry_1.place(relwidth=0.2,relheight=0.7,relx=0.44,rely=0.05)

btn_1=Button(frame_top,
           text="=",
           bg="white",
           font="Arial 13",
           command=calcuation)
btn_1.place(relwidth=0.2,relheight=0.7,relx=0.6,rely=0.05)

entry_2=Entry(frame_top,
              bg="white",
            font="Arial 13")
entry_2.place(relwidth=0.2,relheight=0.7,relx=0.8,rely=0.05)

#1
frame_top1 = LabelFrame(text="subtraction",font="Times 20")
frame_top1.place(relwidth=1,relheight=0.15,relx=0,rely=0.17)
#2
entry_3=Entry(frame_top1,
            bg="white",
            font="Arial 10")
entry_3.place(relwidth=0.2,relheight=0.7,relx=0.1,rely=0.22)

label_1=Label(frame_top1,
            text="-",
           font="Arial 10")
label_1.place(relwidth=0.2,relheight=0.7,relx=0.27,rely=0.22)

entry_4=Entry(frame_top1,
              bg="white",
            font="Arial 10")
entry_4.place(relwidth=0.2,relheight=0.7,relx=0.44,rely=0.22)

btn_2=Button(frame_top1,
           text="=",
           bg="white",
           font="Arial 10",
           command=calcuation_1)
btn_2.place(relwidth=0.2,relheight=0.7,relx=0.6,rely=0.22)

entry_5=Entry(frame_top1,
              bg="white",
            font="Arial 10")
entry_5.place(relwidth=0.2,relheight=0.7,relx=0.8,rely=0.22)

#2
frame_top2 = LabelFrame(text="mulriplicatoin",font="Times 20")
frame_top2.place(relwidth=1,relheight=0.15,relx=0,rely=0.34)
#3
entry_6=Entry(frame_top2,
            bg="white",
            font="Arial 10")
entry_6.place(relwidth=0.2,relheight=0.7,relx=0.1,rely=0.15)

label_2=Label(frame_top2,
            text="*",
           font="Arial 10")
label_2.place(relwidth=0.2,relheight=0.7,relx=0.27,rely=0.15)

entry_7=Entry(frame_top2,
              bg="white",
            font="Arial 10")
entry_7.place(relwidth=0.2,relheight=0.7,relx=0.44,rely=0.15)

btn_3=Button(frame_top2,
           text="=",
           bg="white",
           font="Arial 10",
           command=calcuation_2)
btn_3.place(relwidth=0.2,relheight=0.7,relx=0.6,rely=0.15)

entry_8=Entry(frame_top2,
              bg="white",
            font="Arial 10")
entry_8.place(relwidth=0.2,relheight=0.7,relx=0.8,rely=0.15)

#3
frame_top3 = LabelFrame(text="exponentiation",font="Times 20")
frame_top3.place(relwidth=1,relheight=0.15,relx=0,rely=0.51)
#4
entry_9=Entry(frame_top3,
            bg="white",
            font="Arial 10")
entry_9.place(relwidth=0.2,relheight=0.7,relx=0.1,rely=0.22)

label_3=Label(frame_top3,
            text="**",
           font="Arial 10")
label_3.place(relwidth=0.2,relheight=0.7,relx=0.27,rely=0.22)

entry_10=Entry(frame_top3,
              bg="white",
            font="Arial 10")
entry_10.place(relwidth=0.2,relheight=0.7,relx=0.44,rely=0.22)

btn_4=Button(frame_top3,
           text="=",
           bg="white",
           font="Arial 10",
           command=calcuation_3)
btn_4.place(relwidth=0.2,relheight=0.7,relx=0.6,rely=0.22)

entry_11=Entry(frame_top3,
              bg="white",
            font="Arial 10")
entry_11.place(relwidth=0.2,relheight=0.7,relx=0.8,rely=0.22)

#4
frame_top4 = LabelFrame(text="division",font="Times 20")
frame_top4.place(relwidth=1,relheight=0.15,relx=0,rely=0.68)
#5
entry_12=Entry(frame_top4,
            bg="white",
            font="Arial 10")
entry_12.place(relwidth=0.2,relheight=0.7,relx=0.1,rely=0.22)

label_4=Label(frame_top4,
            text="/",
           font="Arial 10")
label_4.place(relwidth=0.2,relheight=0.7,relx=0.27,rely=0.22)

entry_13=Entry(frame_top4,
              bg="white",
            font="Arial 10")
entry_13.place(relwidth=0.2,relheight=0.7,relx=0.44,rely=0.22)

btn_5=Button(frame_top4,
           text="=",
           bg="white",
           font="Arial 10",
           command=calcuation_4)
btn_5.place(relwidth=0.2,relheight=0.7,relx=0.6,rely=0.22)

entry_14=Entry(frame_top4,
              bg="white",
            font="Arial 10")
entry_14.place(relwidth=0.2,relheight=0.7,relx=0.8,rely=0.22)
#5

frame_top5 = LabelFrame(text="integer division",font="Times 20")
frame_top5.place(relwidth=1,relheight=0.15,relx=0,rely=0.85)
#6
entry_15=Entry(frame_top5,
            bg="white",
            font="Arial 10")
entry_15.place(relwidth=0.2,relheight=0.7,relx=0.1,rely=0.22)

label_5=Label(frame_top5,
            text="//",
           font="Arial 10")
label_5.place(relwidth=0.2,relheight=0.7,relx=0.27,rely=0.22)

entry_16=Entry(frame_top5,
              bg="white",
            font="Arial 10")
entry_16.place(relwidth=0.2,relheight=0.7,relx=0.44,rely=0.22)

btn_5=Button(frame_top5,
           text="=",
           bg="white",
           font="Arial 10",
           command=calcuation_5)
btn_5.place(relwidth=0.2,relheight=0.7,relx=0.6,rely=0.22)

entry_17=Entry(frame_top5,
              bg="white",
            font="Arial 10")
entry_17.place(relwidth=0.2,relheight=0.7,relx=0.8,rely=0.22)
'''
#6
frame_top6 = LabelFrame(text="division remainder",font="Times 20")
frame_top6.place(relwidth=1,relheight=0.3,x=0,y=600)
#7
entry_18=Entry(frame_top6,
            bg="white",
            font="Arial 10")
entry_18.place(relwidth=1,relheight=0.7,x=0,y=600)

label_6=Label(frame_top6,
            text="%",
           font="Arial 10")
label_6.place(relwidth=1,relheight=0.7,x=32,y=600)

entry_19=Entry(frame_top6,
              bg="white",
            font="Arial 10")
entry_19.place(relwidth=1,relheight=7,x=44,y=600)

btn_6=Button(frame_top6,
           text="=",
           bg="white",
           font="Arial 10",
           command=calcuation_6)
btn_6.place(relwidth=1,relheight=7,x=32,y=600)

entry_20=Entry(frame_top6,
              bg="white",
            font="Arial 10")
entry_20.place(relwidth=1,relheight=7,x=74,y=600)
'''       


           


           
