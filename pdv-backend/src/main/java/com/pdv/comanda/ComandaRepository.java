public interface ComandaRepository extends JpaRepository<Comanda, Long> {
    Optional<Comanda> findByNumero(Integer numero);
}