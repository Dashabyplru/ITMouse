import os
pathToFile = 'G:\\Python\\Март\\28.03.22\\задание 3'
pathToFolder1='Folder1'
pathToFolder2='Folder2'
pathToFolder3='Folder3'
try:
    os.makedirs(os.path.join(pathToFolder1,pathToFolder2,pathToFolder3))
except FileExistsError:
    print("Невозможно создать файл %s"%os.path.abspath(pathToFolder1))

    
file='file1.txt'
myFile=open(os.path.join(pathToFolder1,pathToFolder2,file),'w')
myFile.write("folder1"+'\n')
myFile.write(" folder2"+'\n')
myFile.write("  file1"+'\n')
myFile.write("  file2"+'\n')
myFile.write("  folder3"+'\n')
myFile.write("   file3"+'\n')
myFile.write("I like programming"+'\n')
myFile.write("I like learn Python"+'\n')
myFile.close()

file1='file2.txt'
myFile1=open(os.path.join(pathToFolder1,pathToFolder2,file1),'w')
myFile1.write("Belovezhskaya Pushcha is the largest remnant of a relic primeval lowland forest.")
myFile1.close()

file2='file3.txt'
myFile2=open(os.path.join(pathToFolder1,pathToFolder2,pathToFolder3,file2),'w')
myFile2.write(" Ladybug destroys harmful insects - aphids and spider mites.")
myFile2.close()

count=0
def sizeCount(pathToFolder1):
    global count
    listToFolder1 = os.listdir(pathToFolder1)
    for i in listToFolder1:
        if os.path.isfile(os.path.join(pathToFolder1,i)):
            count += os.path.getsize(os.path.join(pathToFolder1,i))
        else:
            sizeCount((os.path.join(pathToFolder1,i)))
        
sizeCount(pathToFolder1)
print(count)
    
