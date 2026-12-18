from modelo.atletismodb import (
    obtener_inscripciones,
    insertar_inscripcion,
    obtener_solo_carreras,
    obtener_solo_corredores
)
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtGui import QIntValidator

class Controller:

    def __init__(self, ventana):


        self.v = ventana #dentro de def __init__ utilizo ventana. 

        self.v.lineEdit_2.setValidator(QIntValidator(1, 9999))

        self.indice = 0

        # Conectar botones
        ventana.pushButton.clicked.connect(self.primero)
        ventana.pushButton_2.clicked.connect(self.ant)
        ventana.pushButton_3.clicked.connect(self.sig)
        ventana.pushButton_4.clicked.connect(self.ult)

        ventana.pushButton_5.clicked.connect(self.nuevo_registro)
        #ventana.pushButton_6.clicked.connect(self.insertar_registro)

        self.v.lineEdit.setDisabled(True)
        self.cargar_datos_db()

        self.actualizarCombo()

    def actualizarCombo(self):
        
        tipos = obtener_solo_corredores()

        for tipo in tipos:
            self.v.comboBox.addItem(tipo[0])

        tipos = obtener_solo_carreras()

        for tipo in tipos:
            self.v.comboBox_2.addItem(tipo[0])

    # Lleno la variable resultado
    def cargar_datos_db(self):
        self.resultado = obtener_inscripciones()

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
        self.indice+=1
        if self.indice<len(self.resultado):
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
        print(self.resultado[self.indice][0])
        self.v.lineEdit.setText(str(self.resultado[self.indice][0]))
        self.v.lineEdit_2.setText(str(self.resultado[self.indice][1]))


    def nuevo_registro(self):
        self.v.lineEdit.setText("")
        self.v.lineEdit_2.setText("")

    #def insertar_registro(self):
    #    insertar_carrera(self.v.lineEdit_2.text(), 
    #                       self.v.lineEdit_3.text().replace(".","").replace(",","."), 
    #                       self.v.dateEdit.date().toString("yyyy-MM-dd"),
    #                       self.v.lineEdit_4.text().replace(".","").replace(",","."))
    #    
    #    self.resultado = obtener_carreras()
    #    self.primero()