from odoo import models, fields, api

class course(models.Model):
    _name = 'school.course'
    _description = 'Almacena cursos'

    name = fields.Char()
    subject_ids = fields.One2many('school.subject', "course_id")

    date_start=fields.Date()
    date_end=fields.Date()

    #Restriccoón de fecha
    _COMPROBAR_FECHA = models.Constraint(
        'CHECK(date_start<date_end)',
        'La fecha de inicio debe ser anterior o igual que la de fin.'
    )