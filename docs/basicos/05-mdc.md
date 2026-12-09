# 5. Máximo Divisor Comum (MDC)

O **MDC** de dois inteiros não nulos é o maior inteiro positivo que divide ambos sem deixar resto.

## Divisores comuns

Um **divisor** de um inteiro é um inteiro não nulo que o divide sem deixar resto. Por exemplo, `6` é divisor de `18`, pois `18 ÷ 6 = 3`.

Divisores positivos de `18`: `1, 2, 3, 6, 9, 18`.  
Divisores positivos de `30`: `1, 2, 3, 5, 6, 10, 15, 30`.

Os divisores comuns são `1, 2, 3` e `6`; o maior deles é `6`. Portanto, `MDC(18, 30) = 6`.

![Ilustração de máximo divisor comum](https://s4.static.brasilescola.uol.com.br/be/2021/08/maximo-divisor-comum.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/maximo-divisor-comum.htm)._

Uma analogia: o MDC encontra o maior tamanho de peça que permite cortar duas fitas em pedaços iguais, sem sobras.

## Fatorando o MDC: quocientes coprimos

Se `d = MDC(a, b)`, escrevemos `a = d × x` e `b = d × y`, onde `x = a/d` e `y = b/d`. Os quocientes `x` e `y` são coprimos: `MDC(x, y) = 1`. Caso tivessem um divisor comum maior que 1, `d` não seria o maior divisor comum de `a` e `b`.

“Coprimos” não quer dizer que os números sejam primos; quer dizer apenas que o MDC entre eles é 1.

## Questões resolvidas

### Montagem de kits com 12 lápis azuis e 18 vermelhos

Uma professora quer montar o maior número possível de kits iguais, usando todos os lápis e sem sobras. Quantos kits pode fazer e quantos lápis de cada cor vão em cada kit?

Fatoramos as quantidades: `12 = 2² × 3` e `18 = 2 × 3²`. Os fatores primos comuns, usando o menor expoente, são `2 × 3`; então `d = MDC(12, 18) = 6`. Portanto, podem ser feitos 6 kits. Cada kit terá `x = 12/6 = 2` lápis azuis e `y = 18/6 = 3` vermelhos:

```text
12 = d × x = 6 × 2
18 = d × y = 6 × 3
MDC(x, y) = MDC(2, 3) = 1
```

Os quocientes 2 e 3 são coprimos, como esperado.

### Montagem de cestas com 20 maçãs e 28 peras

Para fazer o maior número de cestas iguais sem sobras, calculamos `MDC(20, 28)`. Como `20 = 2² × 5` e `28 = 2² × 7`, temos `d = 2² = 4`. Serão 4 cestas, cada uma com `x = 20/4 = 5` maçãs e `y = 28/4 = 7` peras. Os quocientes são coprimos porque `MDC(5, 7) = 1`. Assim, `20 = 4 × 5` e `28 = 4 × 7`.

## Código

`_05MdcMmc` usa `BigInteger`, então cálculos com inteiros grandes não estouram o limite de `long`. Também oferece a decomposição `d, x, y` e a verificação de coprimalidade.

Veja [_05MdcMmc.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_05MdcMmc.java) e [MdcMmcTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/MdcMmcTest.java).
