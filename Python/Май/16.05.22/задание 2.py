from tkinter import*
import tkinter as tk
from tkinter.filedialog import asksaveasfilename
window = tk.Tk()
window.title("")
window.geometry("10000x1000")
window.iconbitmap('Images/icons8-милый-хомяк-30.ico')
ad=['VBA','c#','c++','JavaScript','Java','Python','R','Go','PHP','C','HTML/CSS','SQL','TypeScript','Kotlin',
    'Apex','Groovy','Elixir','Swift']
def saveas():
    a=lang_listbox_1.get(0,END)
    filepath=asksaveasfilename(title="Select",
                               defaultextension="txt",
                               filetypes=[("Текстовые файлы","*.txt"),("","*.*")])
    d=open(filepath,"w")
    print(filepath)
    for i in a:
        d.write(i+"\n")
    d.close()

def perenos():
    a=lang_listbox.curselection()
    reversed_tuple=reversed(a)
    result=tuple(reversed_tuple)
    print(result)
    for g in result:
        lang_listbox_1.insert(g,lang_listbox.get(g))
    for i in result:
        lang_listbox.delete(i)
    
lang_listbox=Listbox(width=75,selectmode=MULTIPLE)
lang_listbox.pack(side=LEFT)
for i in ad:
    lang_listbox.insert(END,i)

btn=Button(text="Перенести",
           bg="white",
            font="Arial 13",
           command=perenos)
btn.pack(side=LEFT)

lang_listbox_1=Listbox(width=75,selectmode=MULTIPLE)
lang_listbox_1.pack(side=LEFT)

btn_1=Button(text="Сохранить как",
           bg="white",
            font="Arial 13",
             command=saveas)
btn_1.pack(side=LEFT)

