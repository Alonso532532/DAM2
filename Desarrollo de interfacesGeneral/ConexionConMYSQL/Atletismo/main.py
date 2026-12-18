from PyQt6.QtWidgets import QApplication, QMainWindow
from PyQt6.QtCore import QLocale

from vista.formularioMenuAtletismo import Ui_MainWindow
from controlador.menu_controlador import Controller

app = QApplication([])
ventana = QMainWindow()

ui = Ui_MainWindow()
ui.setupUi(ventana)

ventana.setWindowTitle("Gestión de Atletismo")

controlador = Controller(ui, ventana)

QLocale.setDefault(QLocale(QLocale.Language.Spanish, QLocale.Country.Spain))

ventana.show()
app.exec()

