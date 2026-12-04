{
    'name': "school",

    'summary': "Gestión de un colegio",

    'description': """
Permite gestionar los datos de un colegio
    """,

    'author': "Alonso",
    'website': "hhttps://picsum.photos/200/300",

    # Categories can be used to filter modules in modules listing
    # Check https://github.com/odoo/odoo/blob/15.0/odoo/addons/base/data/ir_module_category_data.xml
    # for the full list
    'category': 'Uncategorized',
    'version': '0.1',

    # any module necessary for this one to work correctly
    'depends': ['base'],

    # always loaded
    'data': [
        # Se pone antes para que los grupos existan
        'security/group.xml',
        # Descomento la linea de 'security/ir.model.access.csv', para habilitar la seguridad
        'security/ir.model.access.csv',
        'views/views.xml',
        'views/student.xml',
        'views/teacher.xml',
        'views/subject.xml',
        'views/course.xml',
        'views/note.xml',
        'views/templates.xml',
    ],
    # only loaded in demonstration mode
    'demo': [
        'demo/demo.xml',
        'demo/primero.xml',
        'demo/segundo.xml',
    ],
}

