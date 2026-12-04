# -*- coding: utf-8 -*-
from odoo import models, fields, api
#Definimos el modelo de datos
class lista_tareas(models.Model):
    #Nombre y descripcion del modelo de datos
    _name = 'lista_tareas.lista_tareas'
    _description = 'lista_tareas.lista_tareas'

    # Este campo determina el campo que se buscará a la tarea, si no se especifica por defecto será 'name'
    # Se puede poner cualquier valor que esté en la BBDD
    _rec_name = 'id'
    # Permite ordenar por el campo especificado de forma ascendente, si se añade "desc" se hace descendente
    _order = "prioridad desc"

    #Elementos de cada fila del modelo de datos
    #Los tipos de datos a usar en el ORM son
    #https://www.odoo.com/documentation/19.0/developer/reference/addons/orm.html
    #fields

    # "name" es el nombre que va a identificar de forma grafica el elemento de la lista, si se usa "_rec_name" este sirve como un campo más
    name = fields.Char(required= True)

    prioridad = fields.Selection([(1,'Basic'),(10,'Intermediate'),(20,'Completed')])
    urgente = fields.Boolean(compute="_value_urgente", store=True, help="Campo calculado según la prioridad")
    realizada = fields.Boolean()

    #Este computo depende de la variable prioridad
    @api.depends('prioridad')
    #Funcion para calcular el valor de urgente
    
    def _value_urgente(self):
        #Para cada registro
        for record in self:
        #Si la prioridad es mayor que 10, se considera urgente, en otro caso no lo es
            if record.prioridad>10:
                record.urgente = True
            else:
                record.urgente = False