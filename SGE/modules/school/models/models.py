#from odoo import models, fields, api
#from dateutil.relativedelta import relativedelta
#from datetime import date
#
#class student(models.Model):
#    _name = 'school.student'
#    _description = 'school.school'
#
#    name = fields.Char()
#    surname = fields.Char()
#    age = fields.Integer(compute="_calcularAnos", store=True, help="Campo calculado según la fecha de nacimiento")
#    gender = fields.Selection([('1', 'Femenino'),('2', 'Masculino')])
#    provice = fields.Char()
#    dni = fields.Char()
#    fechaNacimiento = fields.Date()
#
#    subject_id = fields.Many2many("school.subject")
#
#    photo = fields.Image(max_with=200, max_heigth=150)
#
#    @api.depends('fechaNacimiento')
#    def _calcularAnos(self):
#     #   if fechaNacimiento!=null:
#        for record in self:
#            record.age = relativedelta(date.today(), record.fechaNacimiento).years
#                
#
#
#    #@api.depends('value')
#    #def _value_pc(self):
#    #    for record in self:
#    #        record.value2 = float(record.value) / 100
#
#
#class subject(models.Model):
#    _name = 'school.subject'
#    _description = 'school.school'
#
#    name = fields.Char()
#    level = fields.Selection([('1', 'Primero'),('2', 'Segundo')])
#
#    student_id = fields.Many2many("school.student")
#    teacher_id = fields.Many2one("school.teacher")
#
#    # Le digo que el campo department_teacher tenga el departamento del profesor con el teacher_id de la asignatura
#    department_teacher = fields.Char(related='teacher_id.department')
#
#
#    #@api.depends('value')
#    #def _value_pc(self):
#    #    for record in self:
#    #        record.value2 = float(record.value) / 100
#
#class teacher(models.Model):
#    _name = 'school.teacher'
#    _description = 'school.school'
#    # Estos elenebtos se van a identificar por el id
#    #_rec_name = 'id'
#
#    name = fields.Char()
#    subject_ids = fields.One2many('school.subject', 'teacher_id')
#    department = fields.Char()
#
#    # Al usar lamda ejecuta la hora actual y no la del arranque del servidor
#    hora1=fields.Datetime(default= lambda self: fields.Datetime.now())
#    # Aquí coge la función del servidor con la hora de arranque del servidor
#    hora2=fields.Datetime(default= fields.Datetime.now())