# Estudo de matemática

O estudo começa pelos fundamentos, em pequenas etapas. Cada assunto tem uma explicação em Markdown, uma classe Java com o cálculo e testes automatizados correspondentes.

## Roteiro

1. [Soma](docs/basicos/01-soma.md)
2. [Subtração](docs/basicos/02-subtracao.md)
3. [Multiplicação](docs/basicos/03-multiplicacao.md)
4. [Divisão e raízes](docs/basicos/04-divisao-e-raizes.md)
   - [Teorema Fundamental da Aritmética](docs/basicos/04a-teorema-fundamental-da-aritmetica.md)
   - [Soma dos divisores](docs/basicos/04b-soma-dos-divisores.md)
5. [Máximo Divisor Comum (MDC)](docs/basicos/05-mdc.md)
6. [Mínimo Múltiplo Comum (MMC)](docs/basicos/06-mmc.md)
   - [Frações com denominadores diferentes](docs/basicos/06a-fracoes-com-denominadores-diferentes.md)
7. [Relação entre MDC e MMC](docs/basicos/07a-identidade-mdc-mmc.md)
   - [Algoritmo de Euclides](docs/basicos/07b-euclides.md)
8. [Grandezas proporcionais](docs/basicos/08-grandezas-proporcionais.md)
9. [Regra de três simples](docs/basicos/09-regra-de-tres-simples.md)
   - [Regra de três composta](docs/basicos/09a-regra-de-tres-composta.md)
10. [Porcentagem](docs/basicos/10-porcentagem.md)
11. [Conjuntos numéricos](docs/basicos/11-conjuntos-numericos.md)

## Organização

- `docs/`: conteúdo separado por assunto.
- `src/main/java/`: classes Java dos cálculos.
- `src/test/java/`: testes das classes.
- `python/`: espaço separado para experiências em Python, como gráficos.

Os exemplos com casas decimais usam `BigDecimal`, evitando os erros de representação que podem aparecer ao usar `double` em cálculos decimais.

## Executar os testes

Com Java 17 ou superior e Maven instalados:

```shell
mvn test
```

Execute o comando na raiz do projeto, onde está o `pom.xml`.
