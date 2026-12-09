# 3. Multiplicação

Multiplicar pode ser entendido como somar grupos iguais. Se cada caixa contém 24 lápis e há 13 caixas, temos `24 × 13 = 24 × (10 + 3) = 240 + 72 = 312` lápis.

![Símbolos das operações matemáticas básicas](https://s4.static.brasilescola.uol.com.br/be/2023/02/sinal-de-mais-menos-vezes-e-divisao-as-quatro-operacoes-matematicas-basicas-em-blocos-de-madeira-coloridos.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/operacoes-matematicas-basicas.htm)._

## Casas e decimais

Na conta armada, cada algarismo do segundo fator multiplica o primeiro. O resultado da dezena fica deslocado uma casa para a esquerda, pois representa grupos de dez.

```text
   24
×  13
----
   72   (24 × 3 unidades)
+ 240   (24 × 1 dezena)
----
  312
```

Para decimais, conte as casas decimais dos fatores e some-as no produto: `1,2 × 0,3` tem duas casas decimais no total; `12 × 3 = 36`, então o produto é `0,36`. É como calcular primeiro o tamanho sem as etiquetas e depois recolocar a unidade de medida correta.

## Código

`_03Multiplicacao.multiplicar` usa `BigDecimal.multiply`, sem arredondamento intermediário.

Veja [_03Multiplicacao.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_03Multiplicacao.java) e [MultiplicacaoTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/MultiplicacaoTest.java).
