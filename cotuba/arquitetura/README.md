# Arquitetura Cotubify

O Cotubify é uma plataforma de autopublicação ponta a ponta voltada para autores independentes e leitores. A plataforma permite que autores façam o controle de versão de seus livros em Markdown via repositórios Git, automatizando a compilação nos formatos PDF e EPUB, enquanto oferece aos leitores uma loja online para navegação, compra segura e download dos e-books.

---

## 🗺️ Diagrama de Contexto (Nível 1)

Este diagrama apresenta o escopo do sistema Cotubify, ilustrando os usuários que interagem com a plataforma e as fronteiras com as integrações e sistemas de terceiros.

```mermaid
C4Context
    title Diagrama de Contexto - Sistema Cotubify

    Person(autor, "Autor", "Escreve livros em Markdown, gerencia preferências e acompanha saldo de vendas.")
    Person(leitor, "Leitor", "Navega no catálogo, compra e-books, faz downloads e recebe notificações.")

    System(cotubify, "Plataforma Cotubify", "Permite a gestão de contas, publicação automatizada via Git, catálogo de vendas e distribuição de e-books.")

    System_Ext(provedorGit, "Provedor Git Externo", "Repositórios remotos (GitHub, GitLab) que armazenam o código-fonte (Markdown) dos livros.")
    System_Ext(gatewayPagamento, "Gateway de Pagamento", "Processa transações financeiras via Pix e Cartão de Crédito.")
    System_Ext(sistemaEmail, "Sistema de E-mail Externo", "Dispara e-mails de notificações, avisos e recibos de compra.")

    %% Relacionamentos dos Usuários
    Rel(autor, cotubify, "Conecta repositório, configura livros e gerencia saldo", "HTTPS")
    Rel(autor, provedorGit, "Escreve e faz controle de versão dos livros", "Git/SSH")
    Rel(leitor, cotubify, "Navega na loja, compra e-books e realiza downloads", "HTTPS")

    %% Relacionamentos do Sistema Central com Externos
    Rel(cotubify, provedorGit, "Clona os arquivos Markdown dos livros dos autores", "Git/HTTPS")
    Rel(cotubify, gatewayPagamento, "Envia dados de cobrança e processa pagamentos", "HTTPS/REST")
    Rel(cotubify, sistemaEmail, "Solicita o disparo de recibos e notificações", "SMTP/REST")

C4Container
    title Diagrama de Container - Plataforma Cotubify

    Person(autor, "Autor", "Escreve livros em Markdown e gerencia sua conta.")
    Person(leitor, "Leitor", "Navega no catálogo e compra e-books.")

    System_Boundary(cotubify_boundary, "Plataforma Cotubify") {
        Container(spa, "Aplicação Web Frontend", "JavaScript / React / Vue", "Interface visual acessada via navegador por Autores e Leitores.")
        Container(api_principal, "API Principal (Backend)", "Java / Spring Boot", "Gerencia regras de negócio, cadastros, catálogo de livros, saldo do autor e integrações.")
        Container(servico_gerador, "Serviço Gerador de Ebooks", "Java / Spring Boot / Cotuba Core", "Clona repositórios e executa o motor do Cotuba para gerar PDFs e EPUBs.")
        ContainerDb(db_relacional, "Banco de Dados Relacional", "PostgreSQL / MySQL", "Armazena dados estruturados: cadastros, metadados dos livros, transações e ledger de saldos.")
        ContainerDb(object_storage, "Armazenamento de Arquivos", "AWS S3 / Compatible Object Storage", "Guarda artefatos estáticos pesados (capas dos livros e arquivos PDF/EPUB gerados).")
    }

    System_Ext(provedorGit, "Provedor Git Externo", "GitHub, GitLab, etc.")
    System_Ext(gatewayPagamento, "Gateway de Pagamento", "Stripe, Asaas, etc.")
    System_Ext(sistemaEmail, "Sistema de E-mail Externo", "SendGrid, AWS SES, etc.")

    %% Comunicação Externa -> Frontend
    Rel(autor, spa, "Acessa painel do autor", "HTTPS")
    Rel(leitor, spa, "Acessa loja online", "HTTPS")

    %% Comunicação Frontend -> Backend
    Rel(spa, api_principal, "Faz requisições assíncronas (API calls)", "HTTPS / JSON REST")

    %% Comunicação Interna entre Containers
    Rel(api_principal, db_relacional, "Lê e grava dados estruturados", "JDBC / JPA")
    Rel(api_principal, servico_gerador, "Solicita geração/atualização de e-book", "HTTP / JSON REST")
    Rel(servico_gerador, object_storage, "Upload dos e-books gerados (.pdf / .epub)", "AWS SDK / HTTPS")
    Rel(api_principal, object_storage, "Upload de capas de livros e leitura de links de download", "AWS SDK / HTTPS")

    %% Comunicação Containers -> Sistemas Externos
    Rel(servico_gerador, provedorGit, "Clona repositório de livros em Markdown", "Git / HTTPS")
    Rel(api_principal, gatewayPagamento, "Processa cobranças (Pix/Cartão)", "HTTPS / REST")
    Rel(api_principal, sistemaEmail, "Envia e-mails transacionais e recibos", "HTTPS / REST / SMTP")
