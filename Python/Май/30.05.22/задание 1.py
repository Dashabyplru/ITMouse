import sqlite3
from sqlite3 import IntegrityError, OperationalError

conn = sqlite3.connect("DB/orders.db")
cur = conn.cursor()
cur.execute('''CREATE TABLE IF NOT EXISTS users(userid INT PRIMARY KEY,
                                                fname TEXT,
                                                lname TEXT,
                                                gender TEXT);''')
try:
    cur.execute('''INSERT INTO users(userid,fname,lname,gender) VALUES('0001','Maria','Kovalenko','female'),('0002','Dima','Vorotaev','male'),
                    ('0003','Peter','Korel','male'),('0004','Mark','Kron','male');''')
    cur.execute('''UPDATE users SET lname="Vetor" where userid=4''')
    cur.execute("DELETE FROM users where userid=0002")
    conn.commit()
except IntegrityError:
    print("Проверка внешнего ключа не удалась")
except OperationalError:
    print("База данных закрыта")

try:
    cur.execute("DELETE FROM users where userid=2")
    cur.execute('''INSERT INTO users(userid,fname,lname,gender) VALUES('0005','Svetlana','Basova','female');''')
    conn.commit()
except OperationalError:
    print("База данных закрыта")

    

conn.close()
        
