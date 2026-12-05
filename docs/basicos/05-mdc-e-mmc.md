# 5. MDC e MMC

O **MDC** (máximo divisor comum) é o maior inteiro positivo que divide dois inteiros sem deixar resto. O **MMC** (mínimo múltiplo comum) é o menor múltiplo positivo que ambos compartilham.

## Múltiplos e divisores

- Um **múltiplo** é o resultado da multiplicação de um número por um inteiro. Por exemplo, `18` é múltiplo de `6`, pois `6 * 3 = 18`. O zero também é múltiplo de `6`, pois `6 * 0 = 0`.
- Um **divisor** é um número inteiro não nulo que divide outro sem deixar resto. Por exemplo, `6` é divisor de `18`, pois `18 ÷ 6 = 3`, com resto zero.

Assim, quando `18` é múltiplo de `6`, `6` também é divisor de `18`.

## Exemplo por divisores e múltiplos

Divisores positivos de 18: `1, 2, 3, 6, 9, 18`.  
Divisores positivos de 30: `1, 2, 3, 5, 6, 10, 15, 30`.  
Logo, `MDC(18, 30) = 6`.

Múltiplos positivos de 18: `18, 36, 54, 72, 90, ...`.  
Múltiplos positivos de 30: `30, 60, 90, ...`.  
Logo, `MMC(18, 30) = 90`.

Analogia: o MDC encontra o maior tamanho de peça que permite cortar duas fitas em pedaços iguais, sem sobras. O MMC encontra quando dois ciclos voltam a coincidir — por exemplo, dois alarmes que tocam em intervalos de 18 e 30 minutos voltam a tocar juntos após 90 minutos.

## Algoritmo de Euclides

O algoritmo de Euclides também pode ser feito por subtrações: subtraímos o menor número do maior e repetimos com o resultado. Por exemplo, para `MDC(100, 90)`:

```text
(100, 90) → (90, 10) → (80, 10) → (70, 10) → (60, 10)
         → (50, 10) → (40, 10) → (30, 10) → (20, 10)
         → (10, 10) → (10, 0)
```

Cada par mostra os números que ainda estamos comparando. Por exemplo, `(100, 90) → (90, 10)` porque `100 - 90 = 10`; depois `(90, 10) → (80, 10)` porque `90 - 10 = 80`. Quando chegamos a `(10, 0)`, o último número diferente de zero é o MDC: `MDC(100, 90) = 10`. Subtrair um número do outro preserva os divisores comuns.

## Fatorando o MDC: os quocientes são coprimos

Se `d = MDC(a, b)`, escrevemos `a = d * x` e `b = d * y`, onde `x = a/d` e `y = b/d`. Os números `x` e `y` são coprimos: `MDC(x, y) = 1`. Caso tivessem um divisor comum maior que 1, `d` não seria o maior divisor comum de `a` e `b`.

“Coprimos” não quer dizer que os números sejam primos; quer dizer apenas que o MDC entre eles é 1.

### Questões resolvidas

**1. Montagem de kits com 12 lápis azuis e 18 vermelhos**

Uma professora quer montar o maior número possível de kits iguais, usando todos os lápis e sem sobras. Quantos kits pode fazer e quantos lápis de cada cor vão em cada kit?

Fatoramos as quantidades: `12 = 2 * 2 * 3` e `18 = 2 * 3 * 3`. Os fatores primos comuns são `2` e `3`, então `d = MDC(12, 18) = 2 * 3 = 6`. Portanto, podem ser feitos 6 kits. Cada kit terá `x = 12/6 = 2` lápis azuis e `y = 18/6 = 3` vermelhos:

```text
12 = d * x = 6 * 2
18 = d * y = 6 * 3
MDC(x, y) = MDC(2, 3) = 1
```

Os quocientes 2 e 3 são coprimos, como esperado.

**2. Montagem de cestas com 20 maçãs e 28 peras**

Para fazer o maior número de cestas iguais sem sobras, calculamos `MDC(20, 28)`. Como `20 = 2 * 2 * 5` e `28 = 2 * 2 * 7`, temos `d = 2 * 2 = 4`. Serão 4 cestas, cada uma com `x = 20/4 = 5` maçãs e `y = 28/4 = 7` peras. Os quocientes são coprimos porque `MDC(5, 7) = 1`. Assim, `20 = 4 * 5` e `28 = 4 * 7`.

## Identidade útil em problemas

Para inteiros não nulos, o produto do MMC pelo MDC é o produto dos números (em valor absoluto):

```text
MMC(a, b) * MDC(a, b) = |a * b|
```

Para encontrar o MMC usando essa identidade:

1. Encontre `MDC(a, b)`; a fatoração em primos ajuda a identificar os fatores comuns.
2. Substitua na identidade `MMC(a, b) * MDC(a, b) = |a * b|`.
3. Isole o MMC, dividindo `|a * b|` pelo MDC.

Assim, se `a = d * x` e `b = d * y`, então `MMC(a, b) = d * |x * y|`.

**Exemplo real: alarmes**

Dois alarmes tocam a cada 12 e 18 minutos. Depois de quantos minutos tocarão juntos novamente?

Fatoramos os intervalos: `12 = 2 * 2 * 3` e `18 = 2 * 3 * 3`. Os fatores primos comuns, usando o menor expoente, são `2 * 3`; logo, `MDC(12, 18) = 6`. Aplicando a identidade:

```text
MMC(12, 18) * 6 = |12 * 18| = 216
MMC(12, 18) = 216/6 = 36 minutos
```

Portanto, os alarmes voltarão a tocar juntos após 36 minutos. Conferindo, `36 = 12 * 3` e `36 = 18 * 2`. Pela forma equivalente, `d = 6`, `x = 12/6 = 2` e `y = 18/6 = 3`, então `MMC = d * |x * y| = 6 * |2 * 3| = 36`.

### Questões resolvidas

**1. Dois sinais luminosos**

Um sinal pisca a cada 8 segundos e outro a cada 12 segundos. Se piscam juntos agora, depois de quanto tempo voltarão a piscar juntos?

Fatoramos: `8 = 2 * 2 * 2` e `12 = 2 * 2 * 3`, portanto `MDC(8, 12) = 2 * 2 = 4`. Usando a identidade:

```text
MMC(8, 12) * 4 = |8 * 12| = 96
MMC(8, 12) = 96/4 = 24 segundos
```

**2. Revisão de duas máquinas**

Uma máquina precisa de revisão a cada 15 dias e outra a cada 20 dias. Se as duas foram revisadas hoje, em quantos dias a revisão voltará a coincidir?

Fatoramos: `15 = 3 * 5` e `20 = 2 * 2 * 5`, então `MDC(15, 20) = 5`. Aplicando a identidade:

```text
MMC(15, 20) * 5 = |15 * 20| = 300
MMC(15, 20) = 300/5 = 60 dias
```

Ela também é útil em questões de olimpíadas e vestibulares, inclusive ITA e IME. Se algum número é zero, o código define `MMC(a, 0) = 0` e a identidade numérica continua válida; não se faz a decomposição por MDC do par `(0, 0)`, pois ela não determina quocientes.

Para números negativos, MMC e MDC são tomados não negativos, por isso o módulo no produto.

## Código

`_05MdcMmc` usa `BigInteger`, então cálculos com inteiros grandes não estouram o limite de `long`. Também oferece a decomposição `d, x, y` e a verificação de coprimalidade.

Veja [_05MdcMmc.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_05MdcMmc.java) e [MdcMmcTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/MdcMmcTest.java).
