package cosnultas.mecanico.servicios;

import cosnultas.mecanico.modelos.Cliente;
import cosnultas.mecanico.modelos.Coche;
import cosnultas.mecanico.repositorios.ClienteRepositorio;
import cosnultas.mecanico.repositorios.CocheRepositorio;
import cosnultas.mecanico.repositorios.RevisionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioMecanico {

    @Autowired
    CocheRepositorio cocheRepositorio;

    @Autowired
    ClienteRepositorio clienteRepositorio;

    @Autowired
    RevisionRepositorio revisionRepositorio;

    public List<Cliente> clientesPorColor(String color) {
        return  clienteRepositorio.findByCochesColorEquals(color);
    }

    public List<Cliente> clientesPorPrecioMayorQue(BigDecimal precio) {
        return  clienteRepositorio.findByCochesPrecioGreaterThan(precio);
    }

    public List<String> clientesConMasCoches() {
        return clienteRepositorio.clientesConMasCoches();
    }

    public List<Coche> cochesConMenosRevisiones() {
        return  cocheRepositorio.cocheConMenosRevisiones();
    }

    public List<String> revisionesPorCoche() {
        return  cocheRepositorio.matriculaYNumeroDeRevisiones();
    }

    public Optional<Cliente> clientePorMatricula(String matricula) {
        return  clienteRepositorio.findByCochesMatriculaEquals(matricula);
    }

    public Optional<Cliente> clientePorCodigoRevision(String codigo) {
        return  clienteRepositorio.findByCochesRevisionesCodigoEquals(codigo);
    }

    public Optional<Object> resumenPorCodigoRevision(String codigo) {
        return  null;
    }
}
