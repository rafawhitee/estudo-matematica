# Estudo de matemática

O estudo começa pelos fundamentos, em pequenas etapas. Cada assunto tem uma explicação em Markdown, uma classe Java com o cálculo e testes automatizados correspondentes.

## Roteiro

1. [Soma](docs/basicos/01-soma.md)
2. [Subtração](docs/basicos/02-subtracao.md)
3. [Multiplicação](docs/basicos/03-multiplicacao.md)
4. [Divisão e raízes](docs/basicos/04-divisao-e-raizes.md)
5. [MDC e MMC](docs/basicos/05-mdc-e-mmc.md)
6. [Grandezas proporcionais](docs/basicos/06-grandezas-proporcionais.md)

## Organização

- `docs/`: conteúdo separado por assunto.
- `src/main/java/`: classes Java, numeradas na ordem dos assuntos.
- `src/test/java/`: testes das classes.
- `python/`: espaço separado para experiências em Python, como gráficos.

Os exemplos com casas decimais usam `BigDecimal`, evitando os erros de representação que podem aparecer ao usar `double` em cálculos decimais.

## Executar os testes

Com Java 17 ou superior e Maven instalados:

```shell
mvn test
```

Execute o comando na raiz do projeto, onde está o `pom.xml`.
