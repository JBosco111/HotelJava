/**
 * Classe que representa uma reserva de hotel.
 * Contém os dados do hóspede, tipo de quarto, dias de estadia e valor da diária.
 */
public class Reserva {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private String nomeHospede;
    private String tipoQuarto;
    private int    numeroDias;
    private double valorDiaria;

    // ─── Construtores ─────────────────────────────────────────────────────────

    /**
     * Construtor completo — todas as informações da reserva.
     *
     * @param nomeHospede  Nome do hóspede
     * @param tipoQuarto   Tipo do quarto (Standard, Luxo, Presidencial…)
     * @param numeroDias   Quantidade de dias de estadia (mínimo 1)
     * @param valorDiaria  Valor cobrado por diária (deve ser positivo)
     */
    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto  = tipoQuarto;
        setNumeroDias(numeroDias);   // usa setter com validação
        setValorDiaria(valorDiaria); // usa setter com validação
    }

    /**
     * Construtor sobrecarregado — cadastro apenas com nome e tipo de quarto.
     * Os campos numeroDias e valorDiaria ficam com valores padrão (1 e 0.0).
     * Os valores reais deverão ser definidos posteriormente via setters.
     *
     * @param nomeHospede Nome do hóspede
     * @param tipoQuarto  Tipo do quarto
     */
    public Reserva(String nomeHospede, String tipoQuarto) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto  = tipoQuarto;
        this.numeroDias  = 1;    // valor padrão mínimo válido
        this.valorDiaria = 0.0;  // deverá ser preenchido depois
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public String getNomeHospede() {
        return this.nomeHospede;
    }

    public String getTipoQuarto() {
        return this.tipoQuarto;
    }

    public int getNumeroDias() {
        return this.numeroDias;
    }

    public double getValorDiaria() {
        return this.valorDiaria;
    }

    // ─── Setters com validação ────────────────────────────────────────────────

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    /**
     * Define o número de dias com validação:
     * o valor mínimo aceito é 1.
     */
    public void setNumeroDias(int numeroDias) {
        if (numeroDias < 1) {
            throw new IllegalArgumentException(
                "O número de dias deve ser pelo menos 1. Valor informado: " + numeroDias
            );
        }
        this.numeroDias = numeroDias;
    }

    /**
     * Define o valor da diária com validação:
     * não pode ser negativo nem zero.
     */
    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0) {
            throw new IllegalArgumentException(
                "O valor da diária deve ser maior que zero. Valor informado: " + valorDiaria
            );
        }
        this.valorDiaria = valorDiaria;
    }

    // ─── Métodos de negócio ───────────────────────────────────────────────────

    /**
     * Calcula e retorna o valor total da hospedagem (dias × diária).
     *
     * @return valor total da reserva
     */
    public double calcularValorTotal() {
        return this.numeroDias * this.valorDiaria;
    }

    // ─── toString ─────────────────────────────────────────────────────────────

    /**
     * Representação textual da reserva, exibindo todos os dados + valor total.
     */
    @Override
    public String toString() {
        return String.format(
            "┌─────────────────────────────────────────┐\n" +
            "│ Hóspede  : %-30s│\n" +
            "│ Quarto   : %-30s│\n" +
            "│ Dias     : %-30d│\n" +
            "│ Diária   : R$ %-27.2f│\n" +
            "│ Total    : R$ %-27.2f│\n" +
            "└─────────────────────────────────────────┘",
            this.nomeHospede,
            this.tipoQuarto,
            this.numeroDias,
            this.valorDiaria,
            this.calcularValorTotal()
        );
    }
}
