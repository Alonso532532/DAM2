package org.iesch.ad.ExamenJpaApplication.servicios;

import jakarta.transaction.Transactional;
import lombok.ToString;
import org.iesch.ad.ExamenJpaApplication.modelos.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelos.Empleado;
import org.iesch.ad.ExamenJpaApplication.repositorios.DepartamentoRepositorio;
import org.iesch.ad.ExamenJpaApplication.repositorios.EmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaServicio {

    @Autowired
    EmpleadoRepositorio empleadoRepositorio;

    @Autowired
    DepartamentoRepositorio departamentoRepositorio;

    public void altaEmpleado(String nombre, String puesto, Double salario, Long idDepto) {
        guardarEmpleado(nombre, puesto, salario, idDepto);
    }

    public void cambiarDepartamento(Long idEmp, Long idDepto) {
        Empleado e = empleadoRepositorio.findById(idEmp).orElseThrow(()->new IllegalArgumentException("El id de empleado no existe"));
        e.setDepartamento(departamentoRepositorio.findById(idDepto).orElseThrow(()->new IllegalArgumentException("El id del departamento no existe")));
        empleadoRepositorio.save(e);
    }

    @Transactional
    public void borrarDepartamento(Long idDepto) {
        Departamento d = departamentoRepositorio.findById(idDepto).orElseThrow(()->new IllegalArgumentException("El id del departamento no existe"));

        for (Empleado empleado : d.getEmpleados()) {
            empleado.setDepartamento(null);
        }

        departamentoRepositorio.delete(d);
    }

    public List<Empleado> empleadosSalarioMayor(Double sal) {
        return empleadoRepositorio.findBySalarioGreaterThan(sal);
    }

    public List<Empleado> empleadosPorDepartamento(String depto) {
        return empleadoRepositorio.findByDepartamentoNombreEquals(depto);
    }

    public List<Empleado> listarEmpleadosConDepartamento() {
        return empleadoRepositorio.empleadosConSuDepartamento();
    }

    public void guardarEmpleado(String nombre, String puesto, Double salario, Long idDep){
        empleadoRepositorio.save(Empleado.builder().nombre(nombre).puesto(puesto).salario(salario).departamento(departamentoRepositorio.findById(idDep).orElseThrow(()->new IllegalArgumentException("El id del departamento no existe"))).build());
    }

    public void eliminarEmpleado(Long id){
        empleadoRepositorio.delete(empleadoRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("El id de empleado no existe")));
    }
}
