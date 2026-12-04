from odoo import models, fields, api

class teacher(models.Model):
    _name = 'school.teacher'
    _description = 'school.school'
    # Estos elenebtos se van a identificar por el id
    #_rec_name = 'id'

    name = fields.Char()
    subject_ids = fields.One2many('school.subject', 'teacher_id')
    department = fields.Char()

    # Al usar lamda ejecuta la hora actual y no la del arranque del servidor
    hora1=fields.Datetime(default= lambda self: fields.Datetime.now())
    # Aquí coge la función del servidor con la hora de arranque del servidor
    hora2=fields.Datetime(default= fields.Datetime.now())