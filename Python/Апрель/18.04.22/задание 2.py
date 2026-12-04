from tkinter import*
from functools import partial
root=Tk()
root.geometry("535x505")
btns=[]
def pokraska(k,m):
    color="green"
    color_1="white"
    for i in range(6):
        for j in range(6):
            (btns[i][j]).config(background=color_1)
            if i==k or j==m:
                (btns[i][j]).config(background=color)
 
for i in range(6):
    btnRow=[]
    for j in range(6):
        btn=Button(text="{0},{1}".format(i,j),
                   background="white",
                   foreground="black",
                   font=16,
                   command=partial(pokraska,i,j))
        btnRow.append(btn)
        btn.grid(row=i,column=j,ipadx=22,ipady=22)
    btns.append(btnRow)



