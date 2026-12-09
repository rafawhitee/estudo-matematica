# 7a. Relação entre MDC e MMC

Para dois inteiros não nulos, o produto do máximo divisor comum pelo mínimo múltiplo comum é igual ao produto dos números em valor absoluto:

```text
MDC(a, b) × MMC(a, b) = |a × b|
```

Assim, conhecendo o MDC, podemos encontrar o MMC dividindo o produto dos números pelo MDC:

```text
MMC(a, b) = |a × b| ÷ MDC(a, b)
```

![Ilustração do cálculo de MDC e MMC](https://s1.static.brasilescola.uol.com.br/be/conteudo/images/existe-um-metodo-pratico-para-calculo-mmc-mdc-5924119b0a1ce.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/calculo-mmc-mdc.htm)._

Por exemplo, se `a = 12` e `b = 18`, então `MDC(12, 18) = 6`. Logo:

```text
MMC(12, 18) = |12 × 18| ÷ 6 = 216 ÷ 6 = 36
```

Outra forma de entender a relação é escrever `a = d × x` e `b = d × y`, onde `d = MDC(a, b)`. Os quocientes `x` e `y` são coprimos, portanto `MMC(a, b) = d × |x × y|`.

## Exemplo: alarmes

Dois alarmes tocam a cada 12 e 18 minutos. Se tocaram juntos agora, depois de quantos minutos tocarão juntos novamente?

Fatoramos os intervalos: `12 = 2² × 3` e `18 = 2 × 3²`. Os fatores primos comuns, usando o menor expoente, são `2 × 3`; logo, `MDC(12, 18) = 6`. Aplicando a identidade:

```text
MMC(12, 18) × 6 = |12 × 18| = 216
MMC(12, 18) = 216 ÷ 6 = 36 minutos
```

Portanto, os alarmes voltarão a tocar juntos após 36 minutos. Conferindo, `36 = 12 × 3` e `36 = 18 × 2`.

## Questões resolvidas

### Dois sinais luminosos

Um sinal pisca a cada 8 segundos e outro a cada 12 segundos. Se piscam juntos agora, depois de quanto tempo voltarão a piscar juntos?

Fatoramos: `8 = 2³` e `12 = 2² × 3`, portanto `MDC(8, 12) = 2² = 4`. Usando a identidade:

```text
MMC(8, 12) × 4 = |8 × 12| = 96
MMC(8, 12) = 96 ÷ 4 = 24 segundos
```

### Revisão de duas máquinas

Uma máquina precisa de revisão a cada 15 dias e outra a cada 20 dias. Se as duas foram revisadas hoje, em quantos dias a revisão voltará a coincidir?

Fatoramos: `15 = 3 × 5` e `20 = 2² × 5`, então `MDC(15, 20) = 5`. Aplicando a identidade:

```text
MMC(15, 20) × 5 = |15 × 20| = 300
MMC(15, 20) = 300 ÷ 5 = 60 dias
```

Essa identidade também é útil em questões de olimpíadas e vestibulares. Para números negativos, MMC e MDC são tomados não negativos, por isso usamos o valor absoluto do produto.

Se um dos números é zero, `MMC(a, 0) = 0` e a igualdade numérica continua válida para `a ≠ 0`. O par `(0, 0)` não é coberto pela fórmula, pois seu MDC não está definido como o maior divisor positivo.
