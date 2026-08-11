# Playwright Java Automation

Projeto de automação de testes Web desenvolvido com **Java + Playwright + TestNG**, utilizando **Maven** para gerenciamento das dependências e execução dos testes.

O projeto utiliza o padrão **Page Object Model (POM)** para organizar os elementos e comportamentos das páginas, facilitando a manutenção e reutilização dos componentes de automação.

## 🛠️ Tecnologias utilizadas

* Java 26
* Playwright Java
* TestNG
* Maven
* Eclipse IDE
* Git / GitHub
* Page Object Model (POM)
* Extent Reports

## 📁 Estrutura do projeto

```text
PlaywrightJavaProject/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   ├── pages/
│       │   │   ├── AdminPage.java
│       │   │   ├── HomePage.java
│       │   │   └── LoginPage.java
│       │   ├── tests/
│       │   │   ├── FirstTest.java
│       │   │   ├── LoginTest.java
│       │   │   └── LoginTest2.java
│       │   └── utils/
│       │       ├── ExtentManager.java
│       │       └── ScreenshotUtil.java
│       └── resources/
├── test-output/
├── .gitignore
├── pom.xml
└── testng.xml
```

### Organização

* **base/** — configuração e inicialização dos testes.
* **pages/** — Page Objects da aplicação e seus locators/ações.
* **tests/** — cenários automatizados e validações.
* **utils/** — classes auxiliares para relatórios e screenshots.
* **test-output/** — relatórios, screenshots e evidências geradas durante a execução.
* **.gitignore** — define arquivos e diretórios que não devem ser versionados pelo Git.
* **pom.xml** — gerenciamento das dependências e configuração Maven.
* **testng.xml** — configuração da suíte de testes TestNG.

# 🚀 Pré-requisitos

Antes de executar o projeto, instale:

### Java JDK

O projeto foi desenvolvido utilizando Java 26.

Verifique a instalação:

```bash
java -version
```

### Maven

Verifique a instalação:

```bash
mvn -version
```

### Git

Verifique a instalação:

```bash
git --version
```

# 📥 Instalação

Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta do projeto:

```bash
cd PlaywrightJavaProject
```

Baixe as dependências:

```bash
mvn clean install
```

# 🎭 Instalação dos navegadores do Playwright

Após instalar as dependências, execute:

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

Para instalar somente o Chromium:

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

# ▶️ Executando os testes

Para executar todos os testes:

```bash
mvn test
```

Ou, para limpar os arquivos anteriores e executar novamente:

```bash
mvn clean test
```

## Executando pelo Eclipse

1. Importe o projeto como **Maven Project**.
2. Aguarde o Maven baixar as dependências.
3. Clique com o botão direito em `testng.xml`.
4. Selecione **Run As → TestNG Suite**.

Também é possível executar uma classe individual em `src/test/java/tests`:

**Run As → TestNG Test**

Exemplos:

```text
FirstTest.java
LoginTest.java
LoginTest2.java
```

# 🧪 Suíte TestNG

O arquivo `testng.xml` centraliza a configuração da execução da suíte de testes.

Exemplo de execução via Maven, caso o `pom.xml` esteja configurado para a suíte:

```bash
mvn test
```

# 📊 Relatórios

Após a execução, os arquivos são gerados em:

```text
test-output/
```

O projeto possui suporte a **Extent Reports**. Para visualizar o relatório, abra:

```text
test-output/ExtentReport.html
```

Também podem ser encontrados arquivos como:

```text
index.html
testng-results.xml
testng-reports.css
testng-reports.js
passed.png
failed.png
skipped.png
```

# 📸 Screenshots

A classe `ScreenshotUtil.java` fornece suporte para captura de evidências durante os testes.

As imagens geradas ficam no diretório:

```text
test-output/
```

Em caso de falha, as evidências podem ser utilizadas para facilitar a análise do cenário.

# 🧱 Arquitetura - Page Object Model

O projeto utiliza **Page Object Model (POM)** para separar a lógica dos testes da interação com a interface.

Fluxo simplificado:

```text
Test
 ↓
Page Object
 ↓
Locator
 ↓
Playwright
 ↓
Aplicação Web
```

Exemplo:

```java
LoginPage loginPage = new LoginPage(page);

loginPage.fillUsername("Admin");
loginPage.fillPassword("senha");
loginPage.clickLogin();
```

Essa abordagem evita a concentração de locators diretamente nas classes de teste e facilita a manutenção da automação.

# 🔎 Locators

O projeto prioriza locators legíveis e estáveis do Playwright sempre que possível.

Exemplos:

```java
page.getByText("Add User");
```

```java
page.getByLabel("Username");
```

```java
page.locator("span.oxd-input-field-error-message");
```

A recomendação é priorizar locators baseados em atributos acessíveis, texto ou características semânticas da interface antes de recorrer a seletores frágeis.

# 🧹 Limpeza

Para remover arquivos gerados pelo Maven:

```bash
mvn clean
```

Para limpar e executar novamente:

```bash
mvn clean test
```

# 🔐 Controle de arquivos com Git

O projeto possui um arquivo **`.gitignore`** configurado para evitar que arquivos temporários, arquivos gerados durante a execução dos testes e outros conteúdos desnecessários sejam enviados para o repositório Git.

Entre os arquivos e diretórios que podem ser ignorados estão:

```text
target/
test-output/
.classpath
.project
.settings/
```

O `.gitignore` ajuda a manter o repositório organizado e evita o versionamento de arquivos específicos do ambiente local ou gerados automaticamente pelas ferramentas utilizadas no projeto.

# 🔄 Fluxo rápido

Após clonar o projeto:

```bash
git clone URL_DO_REPOSITORIO
cd PlaywrightJavaProject
mvn clean install
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
mvn test
```

Depois consulte:

```text
test-output/ExtentReport.html
```

# 📌 Boas práticas

* Manter os locators dentro das classes Page Object.
* Evitar seletores frágeis quando houver alternativas mais estáveis.
* Utilizar asserções do Playwright para validações de elementos da interface.
* Manter os testes independentes sempre que possível.
* Utilizar screenshots como evidência de falhas.
* Não versionar arquivos temporários ou resultados de execução desnecessários.
* Utilizar o `.gitignore` para evitar arquivos gerados ou específicos do ambiente local.
* Não armazenar credenciais diretamente no código-fonte.
* Executar `mvn clean test` antes de realizar o commit das alterações.

# 👨‍💻 Autor

**Gabriel Oliveira**

Projeto desenvolvido para estudos e demonstração de conhecimentos em:

* Automação de testes Web
* Playwright
* Java
* TestNG
* Maven
* Page Object Model
* Testes funcionais e de regressão
* Evidências e relatórios de execução

# 📄 Licença

Este projeto possui finalidade educacional e de demonstração de conhecimentos em automação de testes.
