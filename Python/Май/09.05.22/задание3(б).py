from tkinter import*
import time
root=Tk()
root.title("Time")
root.geometry("300x300")
frame_top = LabelFrame(text="Минское время",font="Times 20")
frame_top.pack()

def tick():
    time1=time.strftime("%X")
    clock.config(text=time1)
    clock.after(500,tick)

clock = Label(frame_top,
              font = "Times 15",
              bg= "lightblue",
              width=27,
              height=15)
clock.pack(fill=BOTH,expand=1)

tick()

root.mainloop()
