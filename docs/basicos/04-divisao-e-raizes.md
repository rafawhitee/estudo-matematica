# 4. Divisão e raízes

Dividir reparte igualmente ou descobre quantos grupos cabem. Se 12 biscoitos são divididos entre 3 pessoas, cada uma recebe `12 ÷ 3 = 4`.

## Termos da divisão

Na divisão inteira `17 ÷ 5`:

- **Dividendo**: `17`, o número que será dividido.
- **Divisor**: `5`, o número pelo qual dividimos; não pode ser zero.
- **Quociente**: `3`, o resultado inteiro da divisão.
- **Resto**: `2`, o que sobra depois de formar 3 grupos de 5.

Esses termos se relacionam por `dividendo = divisor × quociente + resto`: `17 = 5 × 3 + 2`. Na divisão inteira com resto não negativo, o resto é menor que o valor absoluto do divisor. Quando o resto é zero, a divisão é exata. Se continuarmos a divisão usando casas decimais, `17 ÷ 5 = 3,4`.

## Divisão com casas decimais

Para dividir decimais, podemos deslocar a vírgula nos dois números pelo mesmo número de casas. Assim, `4,2 ÷ 0,6` vira `42 ÷ 6`, portanto o resultado é 7. A razão não muda: é como trocar metros por centímetros tanto no total quanto no tamanho de cada pedaço.

Uma dízima periódica, como `1 ÷ 3`, não termina. Por isso, o método Java recebe a quantidade de casas decimais desejada e arredonda para a mais próxima (`HALF_UP`).

## Raiz quadrada

A raiz quadrada de um número não negativo é o valor que, multiplicado por si mesmo, produz esse número: `√49 = 7`, pois `7 × 7 = 49`. Pense na área de um quadrado: se ela mede 49 unidades quadradas, cada lado mede 7 unidades.

Nem toda raiz é inteira. `√2` é irracional: sua expansão decimal não termina nem se repete. Para ela, pedimos uma aproximação, por exemplo `√2 ≈ 1,4142` com quatro casas decimais. A aproximação não é uma igualdade exata.

## Código

`_04Divisao.dividir` exige a escala (casas decimais) do resultado. `_04Divisao.raizQuadrada` também arredonda para a escala pedida. Divisão por zero, radicando negativo e escala negativa são entradas inválidas.

Veja [_04Divisao.java](../../src/main/java/br/com/rafawhitee/estudomatematica/basica/_04Divisao.java) e [DivisaoTest.java](../../src/test/java/br/com/rafawhitee/estudomatematica/basica/DivisaoTest.java).
