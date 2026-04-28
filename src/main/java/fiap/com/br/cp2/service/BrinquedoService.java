package fiap.com.br.cp2.service;

import fiap.com.br.cp2.dto.BrinquedoDTO;
import fiap.com.br.cp2.entity.Brinquedo;
import fiap.com.br.cp2.exception.BrinquedoNotFoundException;
import fiap.com.br.cp2.repository.BrinquedoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class BrinquedoService {


    private final BrinquedoRepository brinquedoRepository;

    public BrinquedoService(BrinquedoRepository brinquedoRepository) {
        this.brinquedoRepository = brinquedoRepository;
    }


    public List<BrinquedoDTO> listarTodos() {
        return brinquedoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    public BrinquedoDTO buscarPorId(Long id) {
        Brinquedo brinquedo = brinquedoRepository.findById(id)
                .orElseThrow(() -> new BrinquedoNotFoundException(id));
        return toDTO(brinquedo);
    }


    public BrinquedoDTO criar(BrinquedoDTO dto) {
        Brinquedo brinquedo = toEntity(dto);
        Brinquedo salvo = brinquedoRepository.save(brinquedo);
        return toDTO(salvo);
    }


    public BrinquedoDTO atualizar(Long id, BrinquedoDTO dto) {
        Brinquedo existente = brinquedoRepository.findById(id)
                .orElseThrow(() -> new BrinquedoNotFoundException(id));


        existente.setNome(dto.getNome());
        existente.setTipo(dto.getTipo());
        existente.setClassificacao(dto.getClassificacao());
        existente.setTamanho(dto.getTamanho());
        existente.setPreco(dto.getPreco());

        Brinquedo atualizado = brinquedoRepository.save(existente);
        return toDTO(atualizado);
    }

    public void excluir(Long id) {
        if (!brinquedoRepository.existsById(id)) {
            throw new BrinquedoNotFoundException(id);
        }
        brinquedoRepository.deleteById(id);
    }

    private BrinquedoDTO toDTO(Brinquedo brinquedo) {
        return new BrinquedoDTO(
                brinquedo.getId(),
                brinquedo.getNome(),
                brinquedo.getTipo(),
                brinquedo.getClassificacao(),
                brinquedo.getTamanho(),
                brinquedo.getPreco()
        );
    }

    private Brinquedo toEntity(BrinquedoDTO dto) {
        return new Brinquedo(
                null,
                dto.getNome(),
                dto.getTipo(),
                dto.getClassificacao(),
                dto.getTamanho(),
                dto.getPreco()
        );
    }
}

