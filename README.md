```markdown
# App de Cadastro de Alunos com Integração ViaCEP

Aplicativo Android desenvolvido em **Kotlin** para o gerenciamento de cadastro e listagem de alunos, utilizando consumo de API REST externa para preenchimento automatizado de endereços.

---

## 🚀 Tecnologias e Ferramentas Utilizadas

* **Linguagem:** Kotlin
* **Plataforma:** Android (Minimum SDK: API 24, Target/Compile SDK: API 37)
* **Arquitetura & Abordagem:** Activities, View Binding / Padrão Modular Simples
* **Comunicação HTTP / API:** Retrofit 2 com conversor Gson
* **Processamento Assíncrono:** Kotlin Coroutines (`Dispatchers.IO` e `Dispatchers.Main`)
* **Persistência:** Repositório em memória (Data Structure estática para fins didáticos)

---

## 📁 Estrutura de Pastas e Arquivos

```text
app/
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── unaerpcadalunos/
        │               ├── Aluno.kt                 # Data class representando o Aluno
        │               ├── EnderecoResponse.kt      # Mapeamento JSON do retorno da API ViaCEP
        │               ├── ViaCepService.kt         # Interface Retrofit e configuração do cliente HTTP
        │               ├── RepositorioAlunos.kt     # Gerenciamento da lista de alunos em memória
        │               ├── MainActivity.kt          # Tela principal (Menu de navegação e ListView de alunos)
        │               └── CadastroActivity.kt      # Tela de formulário com busca assíncrona de CEP
        │
        ├── res/
        │   └── layout/
        │       ├── activity_main.xml                # Layout da listagem principal
        │       └── activity_cadastro.xml            # Layout do formulário de cadastro de endereço
        │
        └── AndroidManifest.xml                      # Declaração de componentes e permissão de INTERNET

```

---

## ⚙️ Funcionalidades Principais

1. **Cadastro de Alunos:** Permite informar o nome do aluno e o CEP.
2. **Integração com ViaCEP:** Ao preencher um CEP válido de 8 dígitos e perder o foco do campo, a aplicação consome a API do ViaCEP de forma assíncrona utilizando *Coroutines* e preenche automaticamente os campos de **Logradouro, Bairro, Cidade e Estado**.
3. **Complemento de Endereço:** Deixa os campos de *Número* e *Complemento* abertos para o preenchimento manual.
4. **Listagem em Tempo Real:** Salva o objeto na base em memória e atualiza dinamicamente a listagem de todos os alunos cadastrados na tela principal (`onResume`).

---

## 🛠️ Como Executar o Projeto

1. Clone este repositório ou baixe o arquivo compactado.
2. Abra o **Android Studio** (versão recente recomendada).
3. Selecione a opção **Open an Existing Project** e aponte para a pasta do projeto.
4. Aguarde a sincronização do Gradle (*Sync Project with Gradle Files*).
5. Conecte um dispositivo físico com a *Depuração USB* ativada ou inicie um *Emulador Virtual (AVD)*.
6. Clique no botão **Run (▶)** para compilar e executar o aplicativo.

```

```
