# 4. Divisão e raízes

Dividir reparte igualmente ou descobre quantos grupos cabem. Se 12 biscoitos são divididos entre 3 pessoas, cada uma recebe `12 ÷ 3 = 4`.

## Termos da divisão

Na divisão inteira `17 ÷ 5`:

- **Dividendo**: `17`, o número que será dividido.
- **Divisor**: `5`, o número pelo qual dividimos; não pode ser zero.
- **Quociente**: `3`, o resultado inteiro da divisão.
- **Resto**: `2`, o que sobra depois de formar 3 grupos de 5.

Esses termos se relacionam por `dividendo = divisor × quociente + resto`: `17 = 5 × 3 + 2`. Na divisão inteira com resto não negativo, o resto é menor que o valor absoluto do divisor. Quando o resto é zero, a divisão é exata. Um resto diferente de zero não significa necessariamente que o quociente seja decimal: podemos continuar a divisão e transformar o resto em casas decimais. Se pararmos em uma quantidade limitada de casas, pode sobrar um resto decimal.

Mais exemplos:

- `23 ÷ 4 = 5`, com resto `3`: `23 = 4 × 5 + 3`.
- `24 ÷ 6 = 4`, com resto `0`: `24 = 6 × 4 + 0`, então a divisão é exata.
- Em `17 ÷ 5`, o quociente inteiro é `3` e o resto é `2`: `17 = 5 × 3 + 2`. Continuando a divisão, `2 ÷ 5 = 0,4`, então `17 ÷ 5 = 3,4` e o resto passa a ser `0`: `17 = 5 × 3,4 + 0`.
- Em `10 ÷ 3`, parando em uma casa decimal, o quociente aproximado é `3,3` e sobra `0,1`: `10 = 3 × 3,3 + 0,1`. Se continuarmos a divisão, as casas decimais continuam.

## Divisão com casas decimais

Para dividir decimais, podemos deslocar a vírgula nos dois números pelo mesmo número de casas, até o divisor ficar inteiro. A razão não muda: é como trocar metros por centímetros tanto no total quanto no tamanho de cada pedaço.

- `4,2 ÷ 0,6 = 42 ÷ 6 = 7`: há 7 pedaços de `0,6` em `4,2`.
- `7,5 ÷ 0,5 = 75 ÷ 5 = 15`: `7,5` litros enchem 15 copos de meio litro.
- `4,8 ÷ 1,2 = 48 ÷ 12 = 4`: uma fita de `4,8` metros rende 4 pedaços de `1,2` metro.

O resultado também pode ter casas decimais, mesmo quando os números da conta são inteiros. Por exemplo, `7 ÷ 2 = 3,5`: ao repartir 7 unidades igualmente entre 2 pessoas, cada uma recebe 3 unidades e meia. Já `1 ÷ 8 = 0,125`; se quisermos apenas duas casas, `1 ÷ 8 ≈ 0,13`, arredondando para a centésima mais próxima.

Uma dízima periódica, como `1 ÷ 3`, não termina. Por isso, o método Java recebe a quantidade de casas decimais desejada e arredonda para a mais próxima (`HALF_UP`).

## Frações nos problemas

Uma fração `a/b` indica `a` partes quando o inteiro foi separado em `b` partes iguais. Dependendo do enunciado, ela pode representar:

- **Uma parte de um inteiro:** se uma pizza foi cortada em 4 pedaços iguais e alguém comeu 3, comeu `3/4` da pizza. A analogia é uma pizza inteira dividida em partes do mesmo tamanho.
- **Uma divisão ou partilha:** 3 barras de chocolate divididas igualmente entre 4 pessoas dão `3 ÷ 4 = 3/4` de barra para cada pessoa. Aqui, `3/4` significa o resultado da partilha, não três pedaços de uma única barra.
- **Uma fração de uma quantidade:** `3/4` de 20 alunos são `20 × 3/4 = 15` alunos. Pense em dividir os 20 em 4 grupos iguais (5 em cada) e juntar 3 grupos.
- **Uma comparação entre quantidades:** se há 2 bolas azuis para cada 3 vermelhas, a razão azul para vermelha é `2/3`. Se a pergunta for qual fração do total de bolas é azul, são `2/(2 + 3) = 2/5`. É importante observar quais quantidades o problema está comparando.

Para interpretar a fração, pergunte: “qual é o inteiro?”, “em quantas partes iguais ele foi dividido?” e “o que o numerador está contando?”. No exemplo da pizza, o inteiro é uma pizza; no exemplo dos alunos, é o grupo de 20; numa comparação, identifique as duas quantidades antes de formar a razão.

## Raiz quadrada

A raiz quadrada de um número não negativo é o valor que, multiplicado por si mesmo, produz esse número: `√49 = 7`, pois `7 × 7 = 49`. Pense na área de um quadrado: se ela mede 49 unidades quadradas, cada lado mede 7 unidades.

Nem toda raiz é inteira. `√2` é irracional: sua expansão decimal não termina nem se repete. Para ela, pedimos uma aproximação, por exemplo `√2 ≈ 1,4142` com quatro casas decimais. A aproximação não é uma igualdade exata.

Uma fórmula que permite aproximar a raiz quadrada de qualquer número positivo é o método de Newton (ou método babilônico):

`x_(n+1) = (x_n + N/x_n) ÷ 2`

![Ilustração da raiz quadrada](https://s2.static.brasilescola.uol.com.br/img/2019/10/Defini%C3%A7%C3%A3o%20de%20raiz%20quadrada.jpeg)

_Imagem: [Brasil Escola](https://brasilescola.uol.com.br/matematica/calculo-raiz-quadrada.htm)._

Aqui, `N` é o número cuja raiz queremos encontrar e `x_n` é uma estimativa atual. Começamos com um palpite positivo e repetimos a fórmula; cada resultado costuma ficar mais perto da raiz. Por exemplo, para `√10`, começando com `x_0 = 3`:

- `x_1 = (3 + 10/3) ÷ 2 ≈ 3,1666667`
- `x_2 = (3,1666667 + 10/3,1666667) ÷ 2 ≈ 3,1622807`
- `x_3 ≈ 3,1622777`, então `√10 ≈ 3,1623` com quatro casas decimais.

Quadrados perfeitos têm uma raiz exata; para outras raízes, repetimos o processo até obter a precisão desejada. As iterações são aproximações, mesmo quando a raiz exata existe. Essa fórmula vale para números positivos; a raiz real de zero é zero, e números negativos não têm raiz quadrada real.

## Código

`_04Divisao.dividir` exige a escala (casas decimais) do resultado. `_04Divisao.raizQuadrada` também arredonda para a escala pedida. Divisão por zero, radicando negativo e escala negativa são entradas inválidas.

Veja [_04Divisao.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_04Divisao.java) e [DivisaoTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/DivisaoTest.java).
