public Comanda buscarPorNumero(Integer numero) {
    return repository.findByNumero(numero)
        .orElseThrow(() -> 
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Comanda não encontrada")
        );
}