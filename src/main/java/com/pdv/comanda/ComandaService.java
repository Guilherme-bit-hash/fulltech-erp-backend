public Comanda criarComanda(Integer numero) {

    if (repository.findByNumero(numero).isPresent()) {
        throw new RuntimeException("Comanda já existe!");
    }

    Comanda comanda = new Comanda();
    comanda.setNumero(numero);
    comanda.setStatus("ABERTA");
    comanda.setDataAbertura(java.time.LocalDateTime.now());

    return repository.save(comanda);
}