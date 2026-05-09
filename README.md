#  Hotel EBAC Palace — Sistema de Controle de Reservas

Projeto acadêmico em Java para gerenciamento de reservas de hotel via terminal. Permite cadastrar, listar, buscar e ordenar reservas com uma interface de menu interativo.

---

##  Funcionalidades

| Opção | Descrição |
|-------|-----------|
| 1 | **Nova reserva** — cadastra hóspede, tipo de quarto, dias e diária |
| 2 | **Listar reservas** — exibe todas as reservas com valor total calculado |
| 3 | **Buscar por nome** — pesquisa parcial e sem distinção de maiúsculas |
| 4 | **Ordenar por dias** — ordena as reservas em ordem decrescente de estadia |
| 5 | **Sair** — encerra o programa |

---

##  Estrutura do Projeto

```
hotel-java-inn/
├── Reserva.java        # Classe modelo da reserva (entidade)
├── SistemaHotel.java   # Classe principal com menu e lógica do sistema
└── README.md
```

### `Reserva.java`

Classe que representa uma reserva. Contém:

- **Atributos:** `nomeHospede`, `tipoQuarto`, `numeroDias`, `valorDiaria`
- **Construtores:** completo (4 parâmetros) e sobrecarregado (apenas nome e tipo)
- **Validações nos setters:**
  - `numeroDias` deve ser ≥ 1
  - `valorDiaria` deve ser > 0
- **Métodos:** `calcularValorTotal()`, getters, setters e `toString()`

### `SistemaHotel.java`

Classe principal com o menu e todas as operações:

- Armazenamento em **vetor fixo** de 10 posições (`Reserva[]`)
- **Cadastro** com sub-menu de tipo de quarto e leitura validada
- **Listagem** iterando o vetor com `for`
- **Busca** case-insensitive com `.toLowerCase().contains()`
- **Ordenação** via Bubble Sort decrescente (`do-while` + `for`)
- **Métodos auxiliares** desacoplados: `lerString`, `lerInteiro`, `lerDouble`, `lerTipoQuarto`

---

##  Pré-requisitos

- **JDK 14 ou superior** — necessário pela sintaxe de switch com arrow (`case 1 -> ...`)

Verifique sua versão:

```bash
java -version
```

---

##  Como compilar e executar

**1. Clone ou baixe os arquivos na mesma pasta**

**2. Compile ambos os arquivos:**

```bash
javac Reserva.java SistemaHotel.java
```

**3. Execute o sistema:**

```bash
java SistemaHotel
```

---

##  Exemplo de uso

```
╔══════════════════════════════════════════╗
║ SISTEMA DE RESERVAS - HOTEL EBAC PALACE  ║
╚══════════════════════════════════════════╝
  Capacidade: 10 reservas

──────────────────────────────────────────
  Reservas cadastradas: 0 / 10
──────────────────────────────────────────
  [1] Nova reserva
  [2] Listar reservas
  [3] Buscar por nome do hóspede
  [4] Ordenar por número de dias (decrescente)
  [5] Sair
──────────────────────────────────────────
  Escolha uma opção: 1

  ── NOVA RESERVA ──
  Nome do hóspede      : Ana Lima
  Tipo do quarto:
    [1] Standard
    [2] Luxo
    [3] Presidencial
  Escolha o tipo (1-3): 2
  Número de dias       : 5
  Valor da diária (R$) : 350,00

  [✔] Reserva cadastrada com sucesso!
┌─────────────────────────────────────────┐
│ Hóspede  : Ana Lima                     │
│ Quarto   : Luxo                         │
│ Dias     : 5                            │
│ Diária   : R$ 350,00                    │
│ Total    : R$ 1750,00                   │
└─────────────────────────────────────────┘
```

---

##  Conceitos e técnicas aplicados

- Tipos primitivos e variáveis (`int`, `double`, `String`, `boolean`)
- Operadores aritméticos
- Entrada e saída de dados (`Scanner`, `System.out.println`)
- Estruturas condicionais: `if`, `else if`, `switch`, operador ternário
- Estruturas de repetição: `for`, `while`, `do-while`
- Vetor (array) de objetos com capacidade fixa
- Classe com atributos, construtor, getters, setters e `toString`
- Encapsulamento com `private` e uso de `this`
- Sobrecarga de construtor
- Desacoplamento em métodos auxiliares
- Tratamento de exceções com `try-catch` e `IllegalArgumentException`
- Comentários de documentação

---

##  Observações

- O valor da diária aceita tanto ponto (`.`) quanto vírgula (`,`) como separador decimal.
- A capacidade máxima é de **10 reservas**. Para aumentar, altere a constante `CAPACIDADE_MAXIMA` em `SistemaHotel.java`.
- Para compatibilidade com **Java 8 ou 11**, substitua a sintaxe `case X -> ...` por `case X: ... break;`.
