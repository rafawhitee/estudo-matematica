# 8. Razão e proporção

Razão é a comparação entre dois números por meio de uma divisão. Uma razão escrita como `a/b` representa o quociente entre `a` e `b`, com `b ≠ 0`. Os termos são chamados **antecedente** (`a`) e **consequente** (`b`).

Por exemplo, em uma turma com 12 meninas e 18 meninos, a razão entre meninas e meninos é:

```text
12/18 = 2/3
```

Isso significa que existem 2 meninas para cada 3 meninos.

## Razões equivalentes

Multiplicar ou dividir os dois termos de uma razão pelo mesmo número não altera seu valor.

```text
2/3 = 4/6 = 10/15
```

Simplificar uma razão é escrever uma fração equivalente com os menores números inteiros possíveis. No exemplo acima, `12/18` simplificada é `2/3`.

### Razões em misturas

Ao juntar misturas, some separadamente o volume de cada componente. Não basta somar ou tirar a média das razões.

Uma mistura tem razão entre as substâncias A e B de `2/3`. Outra tem razão `1/2`. Se juntarmos 20 L da primeira mistura com 15 L da segunda, qual será a razão final entre A e B?

Na primeira mistura, há 2 partes de A e 3 partes de B, totalizando 5 partes. Na segunda, há 1 parte de A e 2 partes de B, totalizando 3 partes.

```text
Primeira mistura (20 L):
A = 20 × 2/5 = 8 L
B = 20 × 3/5 = 12 L

Segunda mistura (15 L):
A = 15 × 1/3 = 5 L
B = 15 × 2/3 = 10 L

Totais:
A = 8 + 5 = 13 L
B = 12 + 10 = 22 L
Razão final A/B = 13/22
```

Portanto, a razão final entre A e B é `13/22`.

### Encontrando os volumes a partir da razão

Uma mistura deve ter razão A:B igual a `4/5`. Como representar os volumes dos componentes sem conhecer o volume total?

A razão indica que, para cada 4 partes de A, há 5 partes de B. Se cada parte tiver volume `x`, então:

```text
A = 4x
B = 5x
```

Por exemplo, escolhendo `x = 1 L`, temos 4 L de A e 5 L de B. Escolhendo `x = 2 L`, temos 8 L de A e 10 L de B. Sem o volume total ou outra quantidade, a razão não determina volumes únicos; ela define apenas a proporção entre eles.

## Proporção

Proporção é a igualdade entre duas razões.

```text
a/b = c/d
```

Nesta proporção, `a` e `d` são os extremos, enquanto `b` e `c` são os meios.

## Propriedade fundamental

Em uma proporção, o produto dos extremos é igual ao produto dos meios:

```text
a/b = c/d  =>  a × d = b × c
```

![Ilustração da propriedade fundamental da proporção](https://s3.static.brasilescola.uol.com.br/be/2020/02/proporcao-propriedade1-2.jpeg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/proporcao.htm)._

Por exemplo:

```text
3/4 = 6/8
3 × 8 = 4 × 6
24 = 24
```

Essa propriedade permite encontrar um termo desconhecido.

```text
3/5 = x/20
3 × 20 = 5 × x
x = 60/5 = 12
```

## Grandezas diretamente proporcionais

Grandezas são diretamente proporcionais quando variam na mesma razão: ao multiplicar uma delas por um número, a outra fica multiplicada pelo mesmo número.

Se 3 cadernos custam R$ 24, mantido o preço por unidade, 5 cadernos custam R$ 40.

```text
quantidade: 3 → 5       fator: 5/3
preço:     24 → 40      fator: 40/24 = 5/3
```

As razões correspondentes são iguais:

```text
24/3 = 40/5 = 8
```

## Grandezas inversamente proporcionais

Grandezas são inversamente proporcionais quando o aumento de uma corresponde à redução proporcional da outra.

Se 4 pessoas fazem um trabalho em 6 dias, 8 pessoas, com o mesmo ritmo, precisam de 3 dias. O produto permanece constante:

```text
4 × 6 = 8 × 3 = 24 pessoa-dias
```

## Relação com a regra de três

Uma proporção pode ser usada para resolver problemas de regra de três. Antes de montar o cálculo, identifique a relação entre as grandezas:

- distância fixa e velocidade: maior velocidade, menor tempo — inversamente proporcionais;
- número de itens e custo unitário fixo: mais itens, maior custo — diretamente proporcionais.

Veja exemplos na [regra de três simples](09-regra-de-tres-simples.md) e na [regra de três composta](09a-regra-de-tres-composta.md).

## Código

`_06Proporcionalidade` resolve os dois modelos a partir de um par conhecido e um novo valor. A escala define quantas casas decimais serão devolvidas.

Veja [_06Proporcionalidade.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_06Proporcionalidade.java) e [ProporcionalidadeTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/ProporcionalidadeTest.java).
