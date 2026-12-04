import random
import string

from odoo import models, fields, api
from dateutil.relativedelta import relativedelta
from datetime import date

class student(models.Model):
    _name = 'school.student'
    _description = 'school.school'

    name = fields.Char()
    surname = fields.Char()
    age = fields.Integer(compute="_calcularAnos", store=True, help="Campo calculado según la fecha de nacimiento")
    gender = fields.Selection([('1', 'Femenino'),('2', 'Masculino')])
    provice = fields.Char()
    dni = fields.Char()
    fechaNacimiento = fields.Date()

    def _get_default_country(self):
        
        codigo = self.env.company.country_id.code
        country = self.env["res.country"].search([("code", "=", codigo)])

        # country=self.env['res.country'].search([('code', '=', 'ES')], limit=1)
        return country

    #nationality = fields.Many2one('res.country', default=68)
    nationality = fields.Many2one('res.country', default=_get_default_country)


    approved = fields.Boolean(default=False)
    state=fields.Selection([("1","Prematricula"),("2","Matriculado"),("3", "Ex-alumno")])
    level=fields.Selection([("1","Primero"),("2","Segundo")])
    password = fields.Char()


    #subject_id = fields.Many2many("school.subject")

    note_ids = fields.One2many("school.note", "student_id")

    photo = fields.Image(max_with=200, max_heigth=150)

    @api.depends('fechaNacimiento')
    def _calcularAnos(self):
     #   if fechaNacimiento!=null:
        for record in self:
            record.age = relativedelta(date.today(), record.fechaNacimiento).years

    def regernerar_password(self):
        for alumno in self:
            aux=""
            for i in range (0,6):
                # Hay que importar algúnas clases como "string" o "random"
                aux=aux+random.choice(string.ascii_letters)
            alumno.password=aux

    #Restricción UNIQUE en Odoo 19
    _dni_uniq = models.Constraint(
        'unique(dni)',
        'El dni ya existe, debe ser único.'
    )
    # Restricción CHECK en Odoo 19
    _LENGTH_DNI_check = models.Constraint(
        'CHECK(LENGTH(dni) >= 3)',
        'El dni debe tener 3 digitos.'
    )
    

     #Para comprobaciones más complejas
    #@api.constrains('dni_check')
    #def _check_dni(self):
    #    letras = ['T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E', 'T'];
    #    #No va lol
    #    if str.upper(self.dni[:-1])!=letras[int(self.dni[-1])]:
    #        raise ValidationError('La letra del DNI es invalida')


#_sql_constraints = [
#    ("check_age", check(age<16), "El alumno es menor de 16 años")
#]

    #@api.depends('value')
    #def _value_pc(self):
    #    for record in self:
    #        record.value2 = float(record.value) / 100
