# 4b. Soma dos divisores

A fatoração em primos também permite somar todos os divisores positivos de um número sem precisar listar cada um. A ideia é escolher, para cada primo da fatoração, todos os expoentes possíveis e somar os valores correspondentes.

![Exemplo visual de múltiplos e divisores](https://s3.static.brasilescola.uol.com.br/be/2020/02/1-divisores.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/multiplos-divisores.htm)._

Se

```text
N = p₁^a₁ × p₂^a₂ × ... × pₖ^aₖ
```

então a soma dos divisores positivos de `N` é:

```text
(1 + p₁ + p₁² + ... + p₁^a₁)
× (1 + p₂ + p₂² + ... + p₂^a₂)
× ...
× (1 + pₖ + pₖ² + ... + pₖ^aₖ)
```

Cada fator entre parênteses soma as opções de potência de um primo. Ao multiplicá-los, obtemos todas as combinações possíveis, isto é, todos os divisores positivos.

## Exemplo: soma dos divisores de 17.640

Usamos a fatoração:

```text
17.640 = 2³ × 3² × 5 × 7²
```

Assim, os divisores positivos são formados escolhendo uma potência de `2` entre `2⁰` e `2³`, de `3` entre `3⁰` e `3²`, de `5` entre `5⁰` e `5¹` e de `7` entre `7⁰` e `7²`. Somamos as opções de cada primo e multiplicamos:

```text
(1 + 2 + 4 + 8) × (1 + 3 + 9) × (1 + 5) × (1 + 7 + 49)
= 15 × 13 × 6 × 57
= 66.690
```

**Resposta: a soma dos divisores positivos de `17.640` é `66.690`.** Essa soma inclui o próprio `17.640` e o `1`. Se a pergunta pedir apenas os divisores próprios (sem o próprio número), subtraímos `17.640`: `66.690 - 17.640 = 49.050`.

## Mais exemplos resolvidos

### Número 10

Fatoramos `10 = 2 × 5`. Então:

```text
(1 + 2) × (1 + 5) = 3 × 6 = 18
```

A soma dos divisores positivos de `10` é `18`.

### Número 50

Fatoramos `50 = 2 × 5²`. Então:

```text
(1 + 2) × (1 + 5 + 25) = 3 × 31 = 93
```

A soma dos divisores positivos de `50` é `93`.

### Número 2.025

Como `2.025 = 45² = 3⁴ × 5²`, temos:

```text
(1 + 3 + 9 + 27 + 81) × (1 + 5 + 25)
= 121 × 31
= 3.751
```

A soma dos divisores positivos de `2.025` é `3.751`.

Para contar quantos divisores existem, em vez de somá-los, veja [Teorema Fundamental da Aritmética](04a-teorema-fundamental-da-aritmetica.md).
