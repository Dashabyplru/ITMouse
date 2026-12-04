from tkinter import*
root = Tk()
root.title("tk")
root.geometry("490x490")
color="yellow"
colour="#ffd826"
clicks=0
btn_text = StringVar()
btn_text.set("Click {0}".format(clicks))
def click_btn():
    global clicks
    global color
    clicks +=1
    if clicks%3==0:
        color="purple"
    elif clicks%2==0:
        color="green"
    elif clicks%2==1:
        color="red"
    btn.config(background=color)
    btn_text.set("Click {0}".format(clicks))
    
btn=Button(fg="white",
           background=color,
           textvariable=btn_text,
           foreground="white",
           padx="400",
           pady="400",
           font="50",
           command=click_btn
           )

    
btn.pack()
root.mainloop()


