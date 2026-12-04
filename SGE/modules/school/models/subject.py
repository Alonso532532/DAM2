from odoo import models, fields, api

class subject(models.Model):
    _name = 'school.subject'
    _description = 'school.school'

    name = fields.Char()
    level = fields.Selection([('1', 'Primero'),('2', 'Segundo')])

    #student_id = fields.Many2many("school.student")
    teacher_id = fields.Many2one("school.teacher")
    
    note_ids = fields.One2many("school.note", "subject_id")

    # Le digo que el campo department_teacher tenga el departamento del profesor con el teacher_id de la asignatura
    department_teacher = fields.Char(related='teacher_id.department')

    course_id = fields.Many2one("school.course")


    #@api.depends('value')
    #def _value_pc(self):
    #    for record in self:
    #        record.value2 = float(record.value) / 100

