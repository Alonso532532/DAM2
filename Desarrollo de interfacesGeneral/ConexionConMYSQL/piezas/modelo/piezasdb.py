from modelo.conexion import conectar

def obtener_piezas():

    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM piezas JOIN tipo ON tipo.Id=piezas.tipo"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_tipos():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM tipo"
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado

def insertar_registros(nombre, precio, unidades, tipo):
    con = conectar()
    cursor = con.cursor()
    sql = "INSERT INTO piezas (Nombre, Precio, Unidades, Tipo) VALUES (%s,%s,%s,%s)"
    # Guardo los datos mandados en una sola variable
    datos = (nombre, precio, unidades, tipo)
    cursor.execute(sql,datos)
    # El commit guarda los cambios en la BBDD
    con.commit()

def actualizar_registro(nombre, precio, unidades, tipo, id):
    con = conectar()
    cursor = con.cursor()
    sql = "update piezas set Nombre = %s, Precio = %s, Unidades = %s, Tipo = %s where Id = %s"
    # Guardo los datos mandados en una sola variable
    datos = (nombre, precio, unidades, tipo, id)
    cursor.execute(sql,datos)
    # El commit guarda los cambios en la BBDD
    con.commit()

def borrar_registro(id):
    con = conectar()
    cursor = con.cursor()
    sql = "delete from piezas where id = %s"
    # Guardo los datos mandados en una sola variable
    datos = (id,)
    cursor.execute(sql,datos)
    # El commit guarda los cambios en la BBDD
    con.commit()