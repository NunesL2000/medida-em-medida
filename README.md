# Conversor de unidades

Versão inicial em desenvolvimento.

Converte comprimento, peso, temperatura, volume e velocidade.

## Uso

Requisitos de referência: Python 3.9 ou superior e JDK 11 ou superior. Execute nesta pasta:

```sh
python executar.py comprimento km mi 10
```

Com JDK 11 ou superior, a chamada direta equivalente é `java Conversor.java comprimento km mi 10`. O utilitário Python procura Java pelo JAVA_HOME, pelo diretório padrão do JDK 27 no Windows ou pelo PATH.

## Testes

```sh
python teste.py
```

## Limites

Unidades: comprimento m km mi ft; peso kg g lb; temperatura C F K; volume L mL gal (galão americano); velocidade m/s km/h mph. Usa ponto decimal.

## Evidência de teste

A suíte e as duas formas de execução foram ensaiadas no Windows com JDK 27 e Python 3.13.3. Foram conferidas conversões ordinárias, zero absoluto e recusas de unidades cruzadas, valores não finitos e resultados de temperatura fora da faixa representável.

## Pendências

As unidades são sensíveis à caixa. O cálculo em ponto flutuante é aproximado. O mínimo de JDK 11 e Python 3.9 informado originalmente segue sem ensaio nesta versão, assim como outros sistemas.

## Contribuição e licença

Inclua o comando, as versões e um valor fictício no relato. Consulte a [licença MIT](LICENSE).
