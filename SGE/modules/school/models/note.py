from odoo import models, fields, api


class note(models.Model):
    _name = 'school.note'
    _description = 'Para almacenar notas de estudiantes en asignaturas'
    _rec_name="note"

    subject_id = fields.Many2one("school.subject")
    student_id = fields.Many2one("school.student")
    note = fields.Float()
    level_subject=fields.Selection(related="subject_id.level")
    student_level=fields.Selection(related="student_id.level")



    # Restricciónes en la nota
    _VALOR_DE_NOTA_NEGATIVO = models.Constraint(
        'CHECK(note >= 0)',
        'La nota debe ser positiva.'
    )

    _VALOR_DE_NOTA_VALDO = models.Constraint(
        'CHECK(note <= 10)',
        'La nota debe ser menor o igual a 10.'
    ) 