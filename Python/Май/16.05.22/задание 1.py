from tkinter import*
import tkinter as tk
from tkinter.filedialog import askopenfilename, asksaveasfilename
window = tk.Tk()
window.title("")
window.geometry("500x500")
window.iconbitmap('Images/icons8-милый-хомяк-30.ico')
def opens():
    filepath=askopenfilename(filetypes=[("Текстовые файлы","*.txt"),("","*.*")])
    print(filepath)
    for line in open(filepath):
        text.insert(END,line)

def saveas():
    a=text.get(1.0,END)
    filepath=asksaveasfilename(title="Select",
                               defaultextension="txt",
                               filetypes=[("Текстовые файлы","*.txt"),("","*.*")])
    d=open(filepath,"w")
    print(filepath)
    d.write(a)
    d.close()
    
    
    
                               
btn=Button(text="Открыть",
           bg="white",
            font="Arial 13",
           command=opens)
btn.place(x=0,y=10)

btn_1=Button(text="Сохранить как",
           bg="white",
            font="Arial 13",
             command=saveas)
btn_1.place(x=0,y=60)

text=Text(width=75)
text.place(x=120,y=10)











window.mainloop()


