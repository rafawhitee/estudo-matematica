# 8. Grandezas diretamente e inversamente proporcionais

Grandezas são diretamente proporcionais quando crescem ou diminuem na mesma razão. São inversamente proporcionais quando, mantendo a situação comparável, o aumento de uma corresponde à diminuição da outra.

## Proporcionalidade direta

Se 3 cadernos custam R$ 24, cada caderno custa R$ 8. Mantido o mesmo preço por unidade, 5 cadernos custam R$ 40.

```text
quantidade:  3 → 5       fator: 5/3
preço:      24 → 40      fator: 40/24 = 5/3
```

As razões correspondentes são iguais: `y₁/x₁ = y₂/x₂`; de forma equivalente, `y₂ = y₁ × x₂/x₁`. Pense numa torneira de vazão constante: se o tempo dobra, o volume de água também dobra.

## Proporcionalidade inversa

Se 4 pessoas fazem um trabalho em 6 dias, e todas trabalham no mesmo ritmo, 8 pessoas precisam de 3 dias. O total de trabalho é o mesmo: `4 × 6 = 8 × 3 = 24 pessoa-dias`.

```text
pessoas: 4 → 8       fator: 2
dias:    6 → 3       fator: 1/2
```

O produto permanece constante: `x₁ × y₁ = x₂ × y₂`; portanto, `y₂ = x₁ × y₁/x₂`. Uma analogia é repartir uma pizza fixa: quanto mais pessoas, menor a parte de cada uma. A analogia só vale quando as condições se mantêm — mais trabalhadores, por exemplo, nem sempre reduzem o prazo exatamente na mesma proporção se houver limites de espaço ou coordenação.

## Cuidado com a regra de três

Antes de montar uma regra de três, decida se as grandezas são diretas ou inversas. Mais velocidade para uma distância fixa significa menos tempo (inversa); mais distância no mesmo ritmo significa mais tempo (direta). Usar a relação errada dá uma resposta numericamente plausível, mas com sentido físico errado.

Veja exemplos de aplicação na [regra de três simples](09-regra-de-tres-simples.md) e na [regra de três composta](09a-regra-de-tres-composta.md).

## Código

`_06Proporcionalidade` resolve os dois modelos a partir de um par conhecido e um novo valor. A escala define quantas casas decimais serão devolvidas.

Veja [_06Proporcionalidade.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_06Proporcionalidade.java) e [ProporcionalidadeTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/ProporcionalidadeTest.java).
