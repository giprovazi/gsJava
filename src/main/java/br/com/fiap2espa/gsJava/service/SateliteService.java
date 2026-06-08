package br.com.fiap2espa.gsJava.service;

import br.com.fiap2espa.gsJava.exception.RecursoNaoEncontradoException;
import br.com.fiap2espa.gsJava.model.Satelite;
import br.com.fiap2espa.gsJava.repository.SateliteRepository;
import br.com.fiap2espa.gsJava.util.SateliteDTO;
import br.com.fiap2espa.gsJava.util.SateliteResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SateliteService {
    private final SateliteRepository repository;

    public SateliteService(SateliteRepository repository) {
        this.repository = repository;
    }

    public SateliteResponseDTO cadastrar(SateliteDTO sateliteDTO){
        Satelite satelite = new Satelite();
        satelite.setNome(sateliteDTO.nome());
        satelite.setAltitude(sateliteDTO.altitude());
        satelite.setOrbita(sateliteDTO.orbita());
        satelite.setTipoSatelite(sateliteDTO.tipoSatelite());

        repository.save(satelite);

        return SateliteResponseDTO.fromEntity(satelite);
    }

    public List<SateliteResponseDTO> listarTodos(){
        return repository.findAll().stream().map(SateliteResponseDTO::fromEntity).toList();
    }

    public SateliteResponseDTO buscarPorId(Long id){
        return SateliteResponseDTO.fromEntity(repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Satélite não encontrado!")));
    }

    public SateliteResponseDTO atualizar(Long id, SateliteDTO sateliteDTO){
        Satelite satelite = repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Satélite não encontrado!"));
        satelite.setNome(sateliteDTO.nome());
        satelite.setTipoSatelite(sateliteDTO.tipoSatelite());
        satelite.setOrbita(sateliteDTO.orbita());
        satelite.setAltitude(sateliteDTO.altitude());

        Satelite atualizado = repository.save(satelite);

        return SateliteResponseDTO.fromEntity(atualizado);
    }

    public void deletar(Long id){
        Satelite satelite = repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Satélite não encontrado!"));
        repository.delete(satelite);
    }
}
