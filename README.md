# Analisador de HTML

Programa em Java que recebe uma URL, faz o download do HTML da página, valida sua estrutura e retorna o texto que está na maior profundidade de tags.

## Como executar

Compile:

`javac HtmlAnalyzer.java`

Execute informando a URL:

`java HtmlAnalyzer https://exemplo.com`

## Saídas possíveis

- Texto mais profundo do HTML
- HTML mal formatado → quando as tags não fecham corretamente
- Erro de conexao → quando não consegue acessar a página

## Tecnologias

- Java
- HttpURLConnection
- Stack
- ArrayList

## Observação


Projeto com implementação simples, sem uso de bibliotecas externas para parsing de HTML.
