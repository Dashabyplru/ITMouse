from tkinter import*
import time
root=Tk()
root.title("Time")
root.geometry("300x300")

def tick():
    time1=time.strftime("%X")
    clock.config(text=time1)
    clock.after(500,tick)

clock = Labeel(font = "Times 15",
              bg= "lightblue",
              width=27,
              height=15)
clock.pack(fill=BOTH,expand=1)

tick()

root.mainloop()
