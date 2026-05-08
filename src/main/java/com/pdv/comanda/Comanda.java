@Entity
public class Comanda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer numero; // digitado manualmente

    private String status; // ABERTA ou FECHADA

    private Double total; // valor total da comanda

    private LocalDateTime dataAbertura;

    private LocalDateTime dataFechamento;

}