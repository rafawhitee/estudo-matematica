# 5. MDC e MMC

O **MDC** (máximo divisor comum) é o maior inteiro positivo que divide dois inteiros sem deixar resto. O **MMC** (mínimo múltiplo comum) é o menor múltiplo positivo que ambos compartilham.

## Múltiplos e divisores

- Um **múltiplo** é o resultado da multiplicação de um número por um inteiro. Por exemplo, `18` é múltiplo de `6`, pois `6 × 3 = 18`. O zero também é múltiplo de `6`, pois `6 × 0 = 0`.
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

Para encontrar o MDC, dividimos e repetimos com o divisor e o resto:

```text
30 = 18 × 1 + 12
18 = 12 × 1 + 6
12 =  6 × 2 + 0
```

Quando o resto chega a zero, o último resto não nulo é o MDC: 6. A ideia vem do fato de que os divisores comuns de `a` e `b` também dividem `a - q × b`, portanto a troca `(a, b) → (b, resto)` preserva os divisores comuns.

## Fatorando o MDC: os quocientes são coprimos

Se `d = MDC(a, b)`, escrevemos `a = d × x` e `b = d × y`, onde `x = a/d` e `y = b/d`. Os números `x` e `y` são coprimos: `MDC(x, y) = 1`. Caso tivessem um divisor comum maior que 1, `d` não seria o maior divisor comum de `a` e `b`.

Exemplo: `18 = 6 × 3` e `30 = 6 × 5`; os quocientes 3 e 5 são coprimos. “Coprimos” não quer dizer que os números sejam primos; quer dizer apenas que o MDC entre eles é 1.

## Identidade útil em problemas

Para inteiros não nulos:

```text
MMC(a, b) × MDC(a, b) = |a × b|
```

Ela é especialmente útil em questões de olimpíadas e vestibulares, inclusive ITA e IME. Usando `a = d × x` e `b = d × y`, com `d = MDC(a,b)` e `MDC(x,y)=1`, temos `MMC(a,b) = d × |x × y|`. Portanto, o produto do MMC pelo MDC é `d² × |x × y|`, que é `|a × b|`.

No exemplo `18, 30`: `90 × 6 = 540 = 18 × 30`. Para números negativos, MMC e MDC são tomados não negativos, por isso o módulo no produto. Se algum número é zero, o código define `MMC(a,0)=0` e a identidade numérica continua válida; não se faz a decomposição por MDC do par `(0,0)`, pois ela não determina quocientes.

## Código

`_05MdcMmc` usa `BigInteger`, então cálculos com inteiros grandes não estouram o limite de `long`. Também oferece a decomposição `d, x, y` e a verificação de coprimalidade.

Veja [_05MdcMmc.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_05MdcMmc.java) e [MdcMmcTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/MdcMmcTest.java).
