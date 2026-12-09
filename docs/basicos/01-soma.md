# 1. Soma

A soma reúne quantidades. Se você tem 23 figurinhas e ganha mais 14, juntar os grupos é somar: `23 + 14 = 37`.

![Símbolos das operações matemáticas básicas](https://s4.static.brasilescola.uol.com.br/be/2023/02/sinal-de-mais-menos-vezes-e-divisao-as-quatro-operacoes-matematicas-basicas-em-blocos-de-madeira-coloridos.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/operacoes-matematicas-basicas.htm)._

## Alinhe as casas

O sinal de igual separa valores que representam a mesma ordem. Ao armar a conta, alinhe unidades com unidades, dezenas com dezenas e centenas com centenas. Com decimais, alinhe também a vírgula: décimos ficam sob décimos, centésimos sob centésimos.

```text
  248
+  37
-----
  285
```

O 7 ocupa a coluna das unidades e o 3, a das dezenas. Na coluna das unidades, `8 + 7 = 15`: escrevemos 5 e reagrupamos 1 dezena. Na coluna seguinte, `4 + 3 + 1 = 8`.

```text
  12,50
+  3,75
-------
  16,25
```

Pense nas casas como gavetas etiquetadas: não se coloca um centavo na gaveta dos reais. Se faltar uma casa decimal, complete com zero; `12,5` representa o mesmo valor que `12,50`.

## Código

`_01Soma.adicionar` recebe `BigDecimal`, que representa decimais sem a aproximação binária típica de `double`. A classe mantém o cálculo direto; o alinhamento das casas é feito naturalmente pelo valor numérico.

Veja [_01Soma.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_01Soma.java) e os casos de [SomaTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/SomaTest.java).
