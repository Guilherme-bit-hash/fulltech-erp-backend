@PostMapping
public Comanda criar(@RequestBody com.pdv.comanda.dto.ComandaDTO comandaDTO) {
    return service.criarComanda(comandaDTO.getNumero());
}