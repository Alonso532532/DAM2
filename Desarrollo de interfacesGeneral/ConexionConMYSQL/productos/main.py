from PyQt6.QtWidgets import QApplication
from PyQt6.QtCore import QLocale

from vista.intermedio import MainWindow
from controlador.producto_controlador import Controller

app = QApplication([])
ventana = MainWindow()
QLocale.setDefault(QLocale(QLocale.Language.Spanish, QLocale.Country.Spain))

controlador = Controller(ventana)
ventana.show()
app.exec()