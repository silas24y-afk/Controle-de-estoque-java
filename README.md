# Controle de Estoque de Roupas (Projeto Faculdade)

Sistema em Java para controlar o estoque de uma loja de roupas, com interface por janelas (`JOptionPane`). Permite cadastrar, pesquisar, atualizar, remover e listar produtos.

![Menu do sistema de estoque](menu.png)

## Funcionalidades

- Inserir produto (nome, peça, marca, tamanho, cor, preço e quantidade)
- Pesquisar produto por ID
- Atualizar nome e preço
- Remover produto
- Listar todos os produtos
- Validar entradas: texto vazio, números inválidos, valores menores ou iguais a zero e opções fora da lista são tratados; Cancelar não trava o programa

## Tecnologias e conceitos

- Java e `javax.swing.JOptionPane`
- Programação orientada a objetos: modelo, interface e implementação
- Encapsulamento com atributos privados, getters e setters
- Array dinâmico implementado manualmente no repositório

## Estrutura

| Arquivo | Responsabilidade |
|---|---|
| `Produto.java` | Modelo do produto e geração automática de ID |
| `ProdutoCRUD.java` | Interface que define as operações |
| `ProdutoRepository.java` | Implementação do CRUD em memória |
| `Principal.java` | Menu e interação com o usuário |

## Como executar

É necessário ter o JDK instalado. Na pasta do projeto, execute:

```bash
javac -encoding UTF-8 *.java
java Principal
```

O programa usa janelas gráficas, portanto precisa ser executado em um ambiente com interface gráfica.

## Colaboração e contribuição

Projeto acadêmico desenvolvido em dupla com **Ygor Tavares** (GitHub: [@Ygoortg](https://github.com/Ygoortg)). O projeto foi construído em colaboração; as contribuições incluem a implementação e organização do sistema de controle de estoque. Os commits do repositório registram as alterações feitas por cada colaborador.

## Limitações e melhorias futuras

- Os produtos ficam apenas em memória e são perdidos ao encerrar o programa.
- Não há testes automatizados.
- Melhorias possíveis: persistência em arquivo ou banco de dados, organização em pacotes e testes com JUnit.
