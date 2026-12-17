package consultasCoches.estudio.servicio;

import consultasCoches.estudio.modelos.Cliente;
import consultasCoches.estudio.modelos.Coche;
import consultasCoches.estudio.modelos.Revision;
import consultasCoches.estudio.repositorios.ClienteRepositorio;
import consultasCoches.estudio.repositorios.CocheRepositorio;
import consultasCoches.estudio.repositorios.RevisionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class TallerServicio {
    @Autowired
    ClienteRepositorio clienteRepositorio;

    @Autowired
    CocheRepositorio cocheRepositorio;

    @Autowired
    RevisionRepositorio revisionRepositorio;


    public List<Cliente> clientesPorColor(String color) {
        return clienteRepositorio.findByCochesColorEquals(color);
    }

    public List<Cliente> clientesPorPrecioMayorQue(BigDecimal precio) {
        return clienteRepositorio.findByCochesPrecioGreaterThan(precio);
    }

    public List<String> clientesConMasCoches() {
        return clienteRepositorio.conMasCohces();
    }

    public List<Coche> cochesConMenosRevisiones() {
        return cocheRepositorio.conMenosRevisiones();
    }

    public List<String> revisionesPorCoche() {
        return cocheRepositorio.infoCoches();
    }

    public Optional<Cliente> clientePorMatricula(String matricula) {
        return clienteRepositorio.findByCochesMatriculaEquals(matricula);
    }

    public Optional<Cliente> clientePorCodigoRevision(String codigo) {
        return clienteRepositorio.findByCochesRevisionesCodigoEquals(codigo);
    }

    public Optional<Object> resumenPorCodigoRevision(String codigo) {
        return null;
    }
}
