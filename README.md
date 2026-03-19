# Atividade 01 - Desenvolvimento do Projeto

### *Título e Descrição: O que você alterou ou implementou.*


Alteramos a cor de rosa claro e branco para tons de verde e laranja, nas configurações introduzimos a opção de mudança de cores, para que o aplicativo se adeque às necessidades e gostos de cada usuário. Implementamos também a função de arrastar a tela (scroll), mais opções de pesquisa e um botão de ajuda no menu inicial.






### *Alterações Realizadas: Uma lista técnica do que foi implementado (ex: "Uso de LazyColumn para listas", "Integração com API", "Persistência de dados", etc.).*


- Implementação de interface utilizando Jetpack Compose


- Uso de LazyColumn para exibição de listas de livros


- Integração com API REST para busca de livros online


- Implementação de sistema de pesquisa (search bar) para encontrar livros por título/autor


- Persistência de dados local com Room Database


- Gerenciamento de estado com ViewModel


- Navegação entre telas utilizando Navigation Component


- Implementação de carregamento assíncrono com coroutines


- Exibição de imagens de capas de livros com Coil


- Criação de sistema de favoritos (salvar livros)


- Tratamento de erros de requisição (ex: falha de internet)


- Organização do projeto seguindo o padrão MVVM (Model-View-ViewModel)


- Implementação de tela de detalhes do livro


- Adição de feedback visual ao usuário (loading, mensagens, etc.)




### *Tecnologias: Versão do Compose, Kotlin e bibliotecas externas utilizadas.*






_*Tecnologias Utilizadas:*_
Kotlin: Linguagem principal do desenvolvimento (versão 1.9.x)
Jetpack Compose: Framework moderno para construção de UI (versão 1.5.x)
Android Studio: Ambiente de desenvolvimento utilizado


_*Bibliotecas e Ferramentas:*_
Navigation Compose: Para navegação entre telas
ViewModel (Android Jetpack): Gerenciamento de estado da interface
LiveData / State: Observação de dados reativos
Room Database: Persistência de dados local
Retrofit: Consumo de API REST
Gson / Moshi: Conversão de JSON
Coil: Carregamento de imagens (capas dos livros)
Coroutines: Execução de tarefas assíncronas
Material 3: Componentes visuais seguindo o design moderno do Android
Controle de versão: Git / GitHub


### *Instruções de Execução: Como compilar e rodar o projeto.*

Instruções de Execução:
A execução do projeto foi realizada por meio do ambiente de desenvolvimento Android Studio. Inicialmente, é necessário abrir o software e selecionar a opção de abertura de projeto, escolhendo o diretório correspondente à aplicação desenvolvida.
Após a abertura, o ambiente realiza automaticamente a sincronização das dependências por meio do Gradle. Caso esse processo não ocorra de forma automática, recomenda-se executá-lo manualmente por meio da opção de sincronização disponível na interface do Android Studio.
Em seguida, deve-se configurar um dispositivo para execução, podendo ser utilizado um emulador Android previamente configurado ou um dispositivo físico conectado ao computador, desde que esteja com a depuração USB ativada.
Por fim, a execução é iniciada ao acionar o comando “Run”, disponível na barra superior do ambiente, ou por meio de atalho específico. O sistema então realiza a compilação do projeto, instala a aplicação no dispositivo selecionado e inicia automaticamente sua execução, permitindo a utilização completa das funcionalidades da biblioteca virtual.
