
import com.pdv.comanda.dto.ComandaDTO;
import jakarta.validation.Valid;
@PostMapping 
//*Post normalmente siginifica criar */

    @ResponseStatus(HttpStatus.CREATED)
    //* Request body "O spring pega o JSON da requisição e transforma em objeto Java 
    // Valid "ativa validação automática*/
    public ComandaResponse criar(@RequestBody @Valid ComandaDTO comandaDTO) {
        return service.criarComanda(comandaDTO);

    }
