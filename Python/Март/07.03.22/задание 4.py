class Person:
    def __init__(self,name,age):
        self.name_ = name
        self.age_ = age

class Employee(Person):
    def display_info(self,companyName):
        print("Имя - %s,возраст - %s,работает в %s"%(self.name_,self.age_,companyName))

class Student(Person):
    def info(self,universityName,courseNumber):
        print("Имя - %s,возраст - %s,учится в %s на %s курсе"%(self.name_,self.age_,universityName,courseNumber))

employee1 = Employee("Екатерина",36)
employee1.display_info("Белгосстрах")

              
student1 = Student("Николай",19)
student1.info("БГУ",3)

