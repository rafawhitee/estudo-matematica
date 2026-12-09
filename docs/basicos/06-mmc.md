# 6. Mínimo Múltiplo Comum (MMC)

O **MMC** de dois inteiros é o menor múltiplo positivo que ambos compartilham.

## Múltiplos comuns

Um **múltiplo** é o resultado da multiplicação de um número por um inteiro. Por exemplo, `18` é múltiplo de `6`, pois `6 × 3 = 18`. O zero também é múltiplo de `6`, pois `6 × 0 = 0`.

Múltiplos positivos de `18`: `18, 36, 54, 72, 90, ...`.  
Múltiplos positivos de `30`: `30, 60, 90, ...`.

O menor múltiplo positivo comum é `90`, portanto `MMC(18, 30) = 90`.

## Calculando o MMC pela fatoração

Fatoramos cada número em primos e escolhemos cada fator primo com o maior expoente que aparece nas fatorações.

Por exemplo, `12 = 2² × 3` e `18 = 2 × 3²`. Escolhemos `2²` e `3²`, então:

```text
MMC(12, 18) = 2² × 3² = 36
```

![Ilustração de cálculo do mínimo múltiplo comum](https://s4.static.brasilescola.uol.com.br/be/2021/08/algoritmo-mmc-ultima-divisao.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/minimo-multiplo-comum-mmc.htm)._

O resultado é divisível pelos dois números: `36 = 12 × 3` e `36 = 18 × 2`.

O MMC também ajuda a somar ou subtrair frações com denominadores diferentes: usamos um múltiplo comum para escrever as frações com partes do mesmo tamanho. Veja [como somar frações com denominadores diferentes](06a-fracoes-com-denominadores-diferentes.md).

## Problemas de ciclos

O MMC ajuda a descobrir quando eventos que se repetem em intervalos diferentes voltarão a acontecer juntos. Dois alarmes que tocam a cada 12 e 18 minutos, por exemplo, voltarão a tocar juntos após `MMC(12, 18) = 36` minutos.

## Questão resolvida: pares cujo MMC é 126.000

**Enunciado:** quantos pares `(a, b)` de inteiros positivos satisfazem `MMC(a, b) = 126 × 10³`, considerando `(a, b)` e `(b, a)` o mesmo par?

Primeiro, fatoramos o MMC desejado:

```text
126 × 10³ = (2 × 3² × 7) × (2³ × 5³)
          = 2⁴ × 3² × 5³ × 7
```

Se `MMC(a, b) = 2⁴ × 3² × 5³ × 7`, os expoentes de cada primo em `a` e `b` não podem ultrapassar os do MMC. Além disso, para cada primo, pelo menos um dos dois expoentes precisa atingir o expoente do MMC.

Para um primo com expoente `e` no MMC, os expoentes em `a` e `b` podem variar de `0` a `e`. Há `(e + 1)²` pares ordenados possíveis, mas `e²` deles têm os dois expoentes menores que `e`. Portanto, o número de escolhas ordenadas que fazem o máximo dos expoentes ser `e` é:

```text
(e + 1)² - e² = 2e + 1
```

Aplicando aos quatro primos:

```text
2⁴: 2 × 4 + 1 = 9 escolhas
3²: 2 × 2 + 1 = 5 escolhas
5³: 2 × 3 + 1 = 7 escolhas
7¹: 2 × 1 + 1 = 3 escolhas
```

Assim, há `9 × 5 × 7 × 3 = 945` pares **ordenados**.

Mas o enunciado considera `(a, b)` e `(b, a)` o mesmo par. Entre os 945 pares ordenados, há exatamente um par que não muda quando trocamos a ordem: `a = b = 126.000`. Os outros 944 pares se agrupam de dois em dois, como `(a, b)` e `(b, a)`. Logo:

```text
(945 - 1) ÷ 2 + 1 = 473
```

**Resposta: existem 473 pares não ordenados de inteiros positivos.**

## Código

O cálculo de MMC também está implementado em [_05MdcMmc.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_05MdcMmc.java), com testes em [MdcMmcTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/MdcMmcTest.java). A relação entre MDC e MMC é explicada em [07a-identidade-mdc-mmc.md](07a-identidade-mdc-mmc.md).
