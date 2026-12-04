from tkinter import*
from functools import partial
root=Tk()
root.geometry("490x490")
class Calc:
    def __init__(self):
        self.entry=" "
    def add_digit(self,digit):
        self.entry.insert(END,digit)

    def add_operation(self,operation):
        self.entry.insert(END,operation)

    def calcuate(self):
        b=self.entry.get()
        self.entry.delete(0,END)
        answer=eval(b)
        self.entry.insert(END,answer)

    def delete(self):
        self.entry.delete(0,END)
 
    def makinginterface(self):
        btn=Button(background="#ff7261",
                   foreground="black",
                   font="Arial 15",
                   text="0",
                   command=partial(self.add_digit,"0"))
        btn.grid(column=1,row=3,ipadx=20,ipady=20)
        
        btn_1=Button(background="#ff8761",
                   foreground="black",
                   font="Arial 15",
                   text="1",
                     command=partial(self.add_digit,"1"))
        btn_1.grid(column=1,row=2,ipadx=20,ipady=20)
        
        btn_2=Button(background="#ffc56e",
                   foreground="black",
                   font="Arial 15",
                   text="2",
                    command=partial(self.add_digit,"2"))
        btn_2.grid(column=2,row=2,ipadx=20,ipady=20)

        btn_3=Button(background="#ffdf7a",
                   foreground="black",
                   font="Arial 15",
                   text="3",
                   command=partial(self.add_digit,"3"))
        btn_3.grid(column=3,row=2,ipadx=20,ipady=20)

        btn_4=Button(background="#d5ff6e",
                   foreground="black",
                   font="Arial 15",
                   text="4",
                   command=partial(self.add_digit,"4"))
        btn_4.grid(column=1,row=1,ipadx=20,ipady=20)

        btn_5=Button(background="#78ffb0",
                   foreground="black",
                   font="Arial 15",
                   text="5",
                   command=partial(self.add_digit,"5"))
        btn_5.grid(column=2,row=1,ipadx=20,ipady=20)

        btn_6=Button(background="#6fc2ff",
                   foreground="black",
                   font="Arial 15",
                   text="6",
                     command=partial(self.add_digit,"6"))
        btn_6.grid(column=3,row=1,ipadx=20,ipady=20)

        btn_7=Button(background="#7581ff",
                   foreground="black",
                   font="Arial 15",
                   text="7",
                     command=partial(self.add_digit,"7"))
        btn_7.grid(column=1,row=0,ipadx=20,ipady=20)

        btn_8=Button(background="#f26bff",
                   foreground="black",
                   font="Arial 15",
                   text="8",
                     command=partial(self.add_digit,"8"))
        btn_8.grid(column=2,row=0,ipadx=20,ipady=20)

        btn_9=Button(background="#ff9bd1",
                   foreground="black",
                   font="Arial 15",
                   text="9",
                     command=partial(self.add_digit,"9"))
        btn_9.grid(column=3,row=0,ipadx=20,ipady=20)

        btn_10=Button(background="#ebc3ff",
                   foreground="black",
                   font="Arial 15",
                   text="+",
                      command=partial(self.add_operation,"+"))
        btn_10.grid(column=4,row=0,ipadx=20,ipady=20)

        btn_11=Button(background="#ebc3ff",
                   foreground="black",
                   font="Arial 15",
                   text="-",
                      command=partial(self.add_operation,"-"))
        btn_11.grid(column=4,row=1,ipadx=20,ipady=20)

        btn_12=Button(background="#ebc3ff",
                   foreground="black",
                   font="Arial 15",
                   text="x",
                      command=partial(self.add_operation,"*"))
        btn_12.grid(column=4,row=2,ipadx=20,ipady=20)

        btn_13=Button(background="#ebc3ff",
                   foreground="black",
                   font="Arial 15",
                   text="//",
                      command=partial(self.add_operation,"/"))
        btn_13.grid(column=4,row=3,ipadx=20,ipady=20)

        btn_14=Button(background="#ebc3ff",
                   foreground="black",
                   font="Arial 15",
                   text="=",
                    command=self.calcuate)
        btn_14.grid(column=2,row=3,ipadx=20,ipady=20)

        btn_15=Button(background="#ebc3ff",
                   foreground="black",
                   font="Arial 12",
                   text="AC",
                    command=self.delete)
        btn_15.grid(column=3,row=3,ipadx=20,ipady=20)
        
        self.entry=Entry(foreground="black",
                    font="Arial 20")
        self.entry.place(x=0,y=330,width=250,height=50)

calc=Calc()
calc.makinginterface()
        
