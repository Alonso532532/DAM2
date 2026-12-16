from vista.formularioCarrerasAtletismo import Ui_MainWindow as C_MainWindow
from vista.formularioInscripcionAtletismo import Ui_MainWindow as I_MainWindow
from PyQt6.QtWidgets import QMainWindow

from controlador.carreras_controlador import Controller as C_Controller
from controlador.inscripciones_controlador import Controller as I_Controller


class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 

        ventana.pushButton.clicked.connect(self.abrirCorredor)
        ventana.pushButton_2.clicked.connect(self.abrirInscripcion)


    def abrirCorredor(self):

        self.ventanaC = QMainWindow()

        self.ui = C_MainWindow()
        self.ui.setupUi(self.ventanaC)

        self.controlador = C_Controller(self.ui)

        self.ventanaC.show()
        

    def abrirInscripcion(self):

        self.ventanaI = QMainWindow()

        self.ui = I_MainWindow()
        self.ui.setupUi(self.ventanaI)
    
        self.controlador = I_Controller(self.ui)

        self.ventanaI.show()