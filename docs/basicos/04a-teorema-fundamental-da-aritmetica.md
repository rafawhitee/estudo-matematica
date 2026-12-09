# 4a. Teorema Fundamental da Aritmética

O Teorema Fundamental da Aritmética diz que todo inteiro maior que 1 pode ser escrito como um produto de números primos de uma única maneira, exceto pela ordem dos fatores.

Por exemplo:

```text
360 = 2 × 2 × 2 × 3 × 3 × 5
    = 2³ × 3² × 5
```

![Exemplo visual de decomposição em fatores primos](https://s4.static.brasilescola.uol.com.br/be/2022/08/matematica-do-zero-decomposicao-em-fatores-primos.jpg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/decomposicao-um-numero-fatores-primos.htm)._

Os números `2`, `3` e `5` são primos. A forma com potências deixa claro quantas vezes cada fator primo aparece.

## Como encontrar os divisores

Se `N = p^a × q^b`, qualquer divisor positivo de `N` tem a forma `p^i × q^j`, em que `0 ≤ i ≤ a` e `0 ≤ j ≤ b`. Cada expoente pode variar de zero até o expoente correspondente em `N`.

Por exemplo, como `360 = 2³ × 3² × 5`, seus divisores têm a forma `2^a × 3^b × 5^c`, com:

- `a` entre `0` e `3` (4 opções);
- `b` entre `0` e `2` (3 opções);
- `c` entre `0` e `1` (2 opções).

Assim, `360` tem `4 × 3 × 2 = 24` divisores positivos. Por exemplo, escolhendo `a = 2`, `b = 1` e `c = 1`, obtemos `2² × 3 × 5 = 60`, que é divisor de `360`.

Em geral, se `N = p₁^a₁ × p₂^a₂ × ... × pₖ^aₖ`, o número de divisores positivos é:

```text
(a₁ + 1) × (a₂ + 1) × ... × (aₖ + 1)
```

Somamos `1` a cada expoente porque as opções começam em zero.

## Divisores que são múltiplos de um primo

Para que um divisor seja múltiplo de `3`, sua fatoração precisa conter pelo menos um fator `3`. Portanto, se `N` tem o fator `3^b`, o expoente de `3` no divisor deve ser de `1` até `b` — não pode ser zero.

Por exemplo, em `360 = 2³ × 3² × 5`, os divisores múltiplos de `3` têm expoente de `3` igual a `1` ou `2` (2 opções). Os expoentes de `2` e `5` têm, respectivamente, 4 e 2 opções. Logo, há `2 × 4 × 2 = 16` divisores positivos de `360` que são múltiplos de `3`.

## Questão resolvida: quantos divisores de 17.640 são múltiplos de 3?

Primeiro, fatoramos `17.640` em primos:

```text
17.640 = 2³ × 3² × 5 × 7²
```

Um divisor positivo qualquer tem a forma:

```text
2^a × 3^b × 5^c × 7^d
```

Primeiro, contamos todos os divisores positivos de `17.640`. Os expoentes podem variar de `0` até o expoente correspondente na fatoração:

```text
4 × 3 × 2 × 3 = 72
```

**Aí está a pegadinha:** esses 72 divisores incluem os casos em que `b = 0`, ou seja, em que o fator `3` aparece como `3⁰ = 1`. Esses divisores não são múltiplos de `3`. Há `4 × 1 × 2 × 3 = 24` deles.

Então, `72 - 24 = 48` divisores são múltiplos de `3`. Também podemos contar diretamente: para ser múltiplo de `3`, `b` deve ser `1` ou `2` (2 opções); `a` tem 4 opções, `c` tem 2 e `d` tem 3:

```text
4 × 2 × 2 × 3 = 48
```

**Resposta: 48 divisores positivos de `17.640` são múltiplos de `3`.**
