from modelo.conexion import conectar

def obtener_carreras():
    con = conectar()
    cursor = con.cursor()
    sql="select * from carreras"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado


def insertar_carrera(carrera, distancia, fecha, importe):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO carreras (Carrera, Distancia, Fecha, Importe) VALUES (%s,%s,%s,%s)"
    # Guardo los datos mandados en una sola variable
    datos = (carrera, distancia, fecha, importe)
    cursor.execute(sql,datos)
    # El commit guarda los cambios en la BBDD
    con.commit()

def obtener_inscripciones():
    con = conectar()
    cursor = con.cursor()
    sql="select * from inscripciones"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado


def insertar_inscripcion(corredor, carrera, dorsal):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO inscripciones (Corredor, Carrera, Dorsal) VALUES (%s,%s,%s)"
    # Guardo los datos mandados en una sola variable
    datos = (corredor, carrera, dorsal)
    cursor.execute(sql,datos)
    # El commit guarda los cambios en la BBDD
    con.commit()

    
def obtener_solo_corredores():
    con = conectar()
    cursor = con.cursor()
    sql="select Corredor from corredores"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_solo_carreras():
    con = conectar()
    cursor = con.cursor()
    sql="select Carrera from carreras"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado