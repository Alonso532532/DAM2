from modelo.piezasdb import (
    obtener_piezas,
    obtener_tipos,
    insertar_registros,
    actualizar_registro,
    borrar_registro
)
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtCore import QLocale
from PyQt6.QtGui import QDoubleValidator, QIntValidator

class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.indice = 0

        # Creo los validadores
        # Comprueba si está entre los valores
        self.v.campo3.setValidator(QDoubleValidator(0.1, 99.99,2))
        self.v.campo4.setValidator(QIntValidator(1, 9999))

        # Conectar botones
        ventana.boton1.clicked.connect(self.primero)
        ventana.boton2.clicked.connect(self.ant)
        ventana.boton3.clicked.connect(self.sig)
        ventana.boton4.clicked.connect(self.ult)

        ventana.botonAgregar.clicked.connect(self.limpiar_campos)
        ventana.botonGuardar.clicked.connect(self.guardar)

        ventana.botonActualizar.clicked.connect(self.actualizar)
        ventana.botonBorrar.clicked.connect(self.borrar)

        self.cargar_combobox()
        self.cargar_datos_db()

    def cargar_combobox(self):

        tipos = obtener_tipos()

        for tipo in tipos:
            self.v.campo5.addItem(tipo[1])

    def cargar_datos_db(self):
        self.resultado = obtener_piezas()

        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    def primero(self):
        self.indice=0
        self.mostrar_registros()

    def ant(self):
        if self.indice>0:
            self.indice-=1
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def sig(self):
        if self.indice<len(self.resultado)-1:
            self.indice+=1
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def ult(self):
        self.indice=(len(self.resultado)-1)
        self.mostrar_registros()


    def mostrar_registros(self):
        print(self.resultado[self.indice][1])
        self.v.campo1.setText(str(self.resultado[self.indice][0]))
        self.v.campo2.setText(self.resultado[self.indice][1])
        self.v.campo3.setText(QLocale().toString(self.resultado[self.indice][2],'f', 2))
        self.v.campo4.setText(str(self.resultado[self.indice][3]))
        self.v.campo5.setCurrentIndex(self.resultado[self.indice][4]-1)

    def limpiar_campos(self):
        self.v.campo1.setText("")
        self.v.campo1.setDisabled(True)
        self.v.campo2.setText("")
        self.v.campo3.setText("")
        self.v.campo4.setText("")
        self.v.campo5.setCurrentIndex(-1)

    def guardar(self):
        if self.v.campo3.hasAcceptableInput():
            precio_mysql=float(self.v.campo3.text().replace(".","").replace(",", "."))
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Número fuera de los límites")
            msg.exec()
            return

        if self.v.campo4.hasAcceptableInput():
            unidades=int(self.v.campo4.text())
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Número fuera de los límites")
            msg.exec()
            return
        
        self.v.campo1.setDisabled(False)
        insertar_registros(self.v.campo2.text(), precio_mysql, unidades, self.v.campo5.currentIndex()+1)
        self.cargar_datos_db()

        msg=QMessageBox()
        msg.setWindowTitle("Aviso")
        msg.setText("Registro añadido")
        msg.exec()

    def actualizar(self):
        if self.v.campo3.hasAcceptableInput():
            precio_mysql=float(self.v.campo3.text().replace(".","").replace(",", "."))
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Número fuera de los límites")
            msg.exec()
            return

        if self.v.campo4.hasAcceptableInput():
            unidades=int(self.v.campo4.text())
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Número fuera de los límites")
            msg.exec()
            return

        actualizar_registro(self.v.campo2.text(), precio_mysql, unidades, self.v.campo5.currentIndex()+1, self.v.campo1.text())
        self.cargar_datos_db()
        self.primero()

    def borrar(self):
        msg=QMessageBox(self.v)
        msg.setWindowTitle("Confirmación")
        msg.setText("¿Seguro que quieres eliminarlo?")
        msg.setStandardButtons(QMessageBox.StandardButton.Yes | QMessageBox.StandardButton.No)
        if msg.exec() == QMessageBox.StandardButton.Yes:
            borrar_registro(self.v.campo1.text())
            self.cargar_datos_db()
            self.primero()
        

    #insertar_registros(self.v.campo2.text(), self.v.campo3.text(), self.v.campo4.text(), self.v.campo5.currentIndex()+1)
    