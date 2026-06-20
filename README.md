# StockFlow - Sistema Distribuído de Gestão de Estoque

Este projeto apresenta um protótipo de **Sistema de Gestão de Estoque Distribuído com Solicitação de Compra Automatizada**. O objetivo principal é resolver a problemática do desabastecimento de insumos (*stockout*) em ambientes industriais e corporativos, automatizando o Ponto de Pedido (PP) sem a necessidade de intervenção humana centralizada.

Desenvolvido de forma individual como parte da Avaliação A3 da disciplina de **Sistemas Distribuídos (2026)**.

---

## 🚀 Conceitos de Sistemas Distribuídos Aplicados

O ecossistema do projeto foi arquitetado para demonstrar na prática os pilares fundamentais da disciplina estudados ao longo do semestre:

* **Middleware:** Utilização do framework **Java Spring Boot** e do contêiner embutido **Apache Tomcat** para abstrair a complexidade de rede de baixo nível (sockets TCP/IP e multithreading), fornecendo uma camada homogênea de desenvolvimento.
* **Transparência de Localização:** O subsistema cliente interage com a aplicação via endpoints padronizados sem reter conhecimento sobre a localização física do servidor ou do banco de dados.
* **Protocolo de Aplicação e Web Services:** Comunicação síncrona baseada estritamente no protocolo **HTTP**, seguindo o padrão arquitetural **REST** com payloads estruturados em formato **JSON**.
* **Persistência de Dados Isolada:** Uso do banco de dados em memória **H2 Database** para simular o isolamento de um nó e garantir respostas em tempo real com baixa latência na rede local.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17** (ou superior)
* **Spring Boot 3.x**
* **Spring Data JPA**
* **H2 Database** (Banco de dados em memória)

---

## ⚙️ Como Executar o Projeto

1. Certifique-se de ter o Java instalado na sua máquina.
2. Execute a classe principal do projeto (`GestaoEstoqueApplication.java`) através da sua IDE de preferência.
3. O servidor subirá automaticamente no endereço: `http://localhost:8080`

---

## 🧪 Metodologia de Testes (PowerShell)

Para validar a integridade transacional do sistema sem dependência de softwares de terceiros, os testes foram conduzidos diretamente via **Windows PowerShell** utilizando o comando `Invoke-RestMethod`.

### 1. Cenário I: Consistência de Estoque Regular (Sem Compra)
Envia um item com quantidade acima do limite mínimo de segurança.

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/estoque -Headers @{"Content-Type"="application/json"} -Body '{"nome":"Componente A","quantidadeAtual":100,"quantidadeMinima":20}'
