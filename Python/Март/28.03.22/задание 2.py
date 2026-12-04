lines=0
for line in open('cool.txt'):
    y=line.count(" ")
    print(line)
    print("Количество символов - %s"%len(line))
    print("Количество слов - %s"%(y+1))
    lines+=1
print("Количество строк - %s"%(lines))
