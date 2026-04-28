package fiap.com.br.cp2.controller;

import fiap.com.br.cp2.dto.BrinquedoDTO;
import fiap.com.br.cp2.service.BrinquedoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/brinquedos")
public class BrinquedoController {

    private final BrinquedoService brinquedoService;

    public BrinquedoController(BrinquedoService brinquedoService) {
        this.brinquedoService = brinquedoService;
    }


    @GetMapping
    public ResponseEntity<List<BrinquedoDTO>> listarTodos() {
        List<BrinquedoDTO> brinquedos = brinquedoService.listarTodos();
        return ResponseEntity.ok(brinquedos); // 200 OK
    }


    @GetMapping("/{id}")
    public ResponseEntity<BrinquedoDTO> buscarPorId(@PathVariable Long id) {
        BrinquedoDTO brinquedo = brinquedoService.buscarPorId(id);
        return ResponseEntity.ok(brinquedo); // 200 OK
    }


    @PostMapping
    public ResponseEntity<BrinquedoDTO> criar(@Valid @RequestBody BrinquedoDTO dto) {
        BrinquedoDTO criado = brinquedoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado); // 201 Created
    }


    @PutMapping("/{id}")
    public ResponseEntity<BrinquedoDTO> atualizar(@PathVariable Long id,
                                                  @Valid @RequestBody BrinquedoDTO dto) {
        BrinquedoDTO atualizado = brinquedoService.atualizar(id, dto);
        return ResponseEntity.ok(atualizado); // 200 OK
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        brinquedoService.excluir(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}

