
# 💱 Conversor de Moeda em Kotlin

Este é um projeto simples em **Kotlin** que simula um **conversor de moeda** via linha de comando (CLI). O usuário informa um valor em **Reais (BRL)** e escolhe para qual moeda deseja converter: **Dólar (USD)**, **Euro (EUR)** ou **Libra Esterlina (GBP)**. A conversão é feita com base em taxas fixas.

---

## 📌 Funcionalidades

- Entrada de valor em BRL
- Seleção de moeda de destino
- Conversão do valor com base em taxa pré-definida
- Exibição do resultado formatado

---

## 🛠️ Tecnologias Utilizadas

- [Kotlin](https://kotlinlang.org/)
- Kotlin CLI (linha de comando)
- `Scanner` para leitura de dados

---

## ▶️ Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/joaopauloleitecosta/conversormoeda.git
cd conversormoeda
```

2. Compile o código com o Kotlin Compiler:
```bash
kotlinc ConversorMoeda.kt -include-runtime -d ConversorMoeda.jar
```

3. Execute:
```bash
java -jar ConversorMoeda.jar
```

---

## 🧪 Exemplo de Execução

```
=== Conversor de Moeda ===
Digite o valor em Reais (BRL): 100
Escolha a moeda para conversão:
1 - Dólar (USD)
2 - Euro (EUR)
3 - Libra Esterlina (GBP)
Opção: 1
R$100.00 equivale a 19.61 USD
```

---

## 🚀 Melhorias Futuras

- Buscar taxas de câmbio em tempo real via API
- Adicionar mais moedas
- Tratar erros de entrada (ex: letras ao invés de números)
- Salvar histórico de conversões em arquivo `.txt`
- Criar uma versão Android do aplicativo

---

## 🧠 Aprendizados

Este projeto foi desenvolvido como parte de um estudo para aprender Kotlin com foco prático. Ele demonstra os conceitos básicos de:

- Entrada/saída de dados
- Tipos de variáveis
- Funções e parâmetros
- Condicionais `when`
- Formatação de números

---

## 📄 Licença

Este projeto está licenciado sob a [MIT License](LICENSE).

---

## ✍️ Autor

Desenvolvido por **João Paulo** – [LinkedIn](https://www.linkedin.com/in/joaopauloleitecosta/)
