from tkinter import*

IT=['VBA','c#','c++','JavaScript','Java','Python','R','Go','PHP','C','HTML/CSS','SQL','TypeScript','Kotlin',
    'Apex','Groovy','Elixir','Swift','VBA','c#','c++','JavaScript','Java','Python','R','Go','PHP','C','HTML/CSS',
    'SQL','TypeScript','Kotlin','Apex','Groovy','Elixir','Swift']

root = Tk()
root.geometry("300x300")
root.config(bg="#259080")

scrollbar=Scrollbar(root,orient="horizontal")
scrollbar.pack(side=BOTTOM,fill=X)

lang_listbox=Listbox(xscrollcommand=scrollbar.set,width=20)

for t in IT:
    lang_listbox.insert(END,t)

    
lang_listbox.pack(side=LEFT,fill=Y)


scrollbar.config(command=lang_listbox.xview())
root.mainloop()
    
