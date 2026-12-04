from PyQt6.QtWidgets import QApplication

from vista.intermedio import MainWindow
from controlador.producto_controlador import Controller

app = QApplication([])
ventana = MainWindow()

controlador = Controller(ventana)
ventana.show()
app.exec()