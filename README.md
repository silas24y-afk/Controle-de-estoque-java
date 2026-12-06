# Controle de Estoque de Roupas (Projeto Faculdade)

Sistema em Java para controlar o estoque de uma loja de roupas, com interface por janelas (`JOptionPane`). Permite cadastrar, pesquisar, atualizar, remover e listar produtos.

![Menu do sistema de estoque](menu.png)


Projeto desenvolvido em dupla na faculdade com [Ygor Tavares](https://github.com/Ygoortg). A versão dele está em [Gerenciamento-de-estoque](https://github.com/Ygoortg/Gerenciamento-de-estoque).

## Funcionalidades

- Inserir produto (nome, peça, marca, tamanho, cor, preço e quantidade)
- Pesquisar produto por ID
- Atualizar nome e preço
- Remover produto
- Listar todos os produtos
- Validação das entradas: texto vazio, números inválidos, valores menores ou iguais a zero e opção fora da lista são tratados, e o botão Cancelar não trava o programa

## Tecnologias e conceitos

- Java e `javax.swing.JOptionPane`
- Programação orientada a objetos: classe de modelo, interface e implementação
- Encapsulamento (atributos privados com getters e setters)
- Array dinâmico implementado manualmente no repositório (crescimento do array e remoção com deslocamento de elementos)

## Estrutura

| Arquivo | Responsabilidade |
|---|---|
| `Produto.java` | Modelo: dados do produto e geração automática de ID |
| `ProdutoCRUD.java` | Interface com as operações do sistema |
| `ProdutoRepository.java` | Implementação do CRUD em memória |
| `Principal.java` | Menu e interação com o usuário |

## Como executar

É preciso ter o JDK instalado.

```bash
git clone https://github.com/silas24y-afk/Controle-de-estoque-java.git
cd Controle-de-estoque-java
javac -encoding UTF-8 *.java
java Principal
```

## Limitações conhecidas

- Os dados ficam apenas na memória e são perdidos ao fechar o programa.
- Não há testes automatizados.

## Próximos passos

- Salvar os dados em arquivo ou banco
- Organizar o código em pacotes (`modelo`, `repositorio`, `main`)
- Adicionar testes com JUnit
