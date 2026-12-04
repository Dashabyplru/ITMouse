import os
'''
c=input("Введите название файла: ")
pathToFile=c
myFile=open(pathToFile,'w')
while True:
    a=input(" ")
    if a == "":
        break
    myFile.write(a+'\n')
myFile.close()'''
for line in open('cool.txt'):
    y=line.count(" ")
    print(line)
    print("Количество символов - %s"%len(line))
    print("Количество слов - %s"%(y+1))
print("Количество строк - %s"%(open('cool.txt')))

        

