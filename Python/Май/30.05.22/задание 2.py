import sqlite3
from sqlite3 import IntegrityError, OperationalError

conn = sqlite3.connect("DB/orders.db")
cur = conn.cursor()
cur.execute('''CREATE TABLE IF NOT EXISTS orders(orderid INT PRIMARY KEY,
                                                date DATE,
                                                userid INT,
                                                total INT);''')
try:
    cur.execute('''INSERT INTO orders(orderid,date,userid,total) VALUES('0001','2020-01-01','1','178'),('0002','2020-01-03','3','39'),
                    ('0003','2020-01-07','4','153'),('0004','2020-01-10','5','110');''')
    conn.commit()
except IntegrityError:
    print("Проверка внешнего ключа не удалась")
except OperationalError:
    print("База данных закрыта")

conn.close()
