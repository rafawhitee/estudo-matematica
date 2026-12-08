# 7b. Algoritmo de Euclides

O algoritmo de Euclides calcula o MDC repetindo operações com os números dados até chegar a um resto ou uma diferença igual a zero.

## Método das subtrações

Subtraímos o menor número do maior e repetimos com o resultado. Por exemplo, para `MDC(100, 90)`:

### Exemplo com duas cordas

Imagine duas cordas, uma de `8` metros e outra de `6` metros. O maior tamanho de pedaço que corta as duas sem sobras é o MDC. Como `8 - 6 = 2`, qualquer tamanho que divide as duas cordas também divide a diferença de `2` metros. Por isso, podemos trocar o par `(8, 6)` por `(6, 2)` sem alterar os divisores comuns:

![Duas cordas de 8 m e 6 m; a diferença entre elas mede 2 m, e ambas podem ser cortadas em pedaços de 2 m.](../../images/algoritmo_euclides_01.png)

Assim, `MDC(8, 6) = MDC(6, 8 - 6) = MDC(6, 2) = 2`.

```text
(100, 90) → (90, 10) → (80, 10) → (70, 10) → (60, 10)
         → (50, 10) → (40, 10) → (30, 10) → (20, 10)
         → (10, 10) → (10, 0)
```

Cada par mostra os números que ainda estamos comparando. Por exemplo, `(100, 90) → (90, 10)` porque `100 - 90 = 10`; depois `(90, 10) → (80, 10)` porque `90 - 10 = 80`.

Quando chegamos a `(10, 0)`, o último número diferente de zero é o MDC: `MDC(100, 90) = 10`. Subtrair um número do outro preserva os divisores comuns.

### Exemplo 1: MDC(18, 30)

Começamos com `18` e `30`:

```text
(18, 30) → (18, 12) → (6, 12) → (6, 6) → (6, 0)
```

As operações foram:

- `30 - 18 = 12`;
- `18 - 12 = 6`;
- `12 - 6 = 6`;
- `6 - 6 = 0`.

Portanto, `MDC(18, 30) = 6`.

### Exemplo 2: MDC(48, 18)

```text
(48, 18) → (30, 18) → (12, 18) → (12, 6) → (6, 6) → (6, 0)
```

Subtraindo o menor número do maior em cada passo:

- `48 - 18 = 30`;
- `30 - 18 = 12`;
- `18 - 12 = 6`;
- `12 - 6 = 6`;
- `6 - 6 = 0`.

Logo, `MDC(48, 18) = 6`.

## Método das divisões sucessivas

Também podemos dividir o número maior pelo menor e substituir o par pelo divisor e pelo resto. Repetimos até o resto ser zero:

```text
(a, b) → (b, resto da divisão de a por b)
```

O último divisor encontrado, isto é, o último resto diferente de zero, é o MDC.

### Exemplo 3: MDC(100, 90)

```text
100 ÷ 90 = 1, resto 10
 90 ÷ 10 = 9, resto 0
```

Como o primeiro resto não nulo é `10`, temos `MDC(100, 90) = 10`.

Em forma de pares:

```text
(100, 90) → (90, 10) → (10, 0)
```

### Exemplo 4: MDC(48, 18)

```text
48 ÷ 18 = 2, resto 12
18 ÷ 12 = 1, resto 6
12 ÷ 6 = 2, resto 0
```

Em forma de pares:

```text
(48, 18) → (18, 12) → (12, 6) → (6, 0)
```

O último resto diferente de zero é `6`, portanto `MDC(48, 18) = 6`.

## Por que o algoritmo funciona

Se dois números têm um divisor comum, esse divisor também divide a diferença entre eles. Assim, substituindo o par `(a, b)` por `(b, a - b)`, não perdemos o maior divisor comum.

No método das divisões, usamos a mesma ideia com a divisão inteira:

```text
a = b * quociente + resto
```

Qualquer divisor comum de `a` e `b` também divide o resto. Quando o resto chega a zero, o divisor usado naquele passo é o MDC.
