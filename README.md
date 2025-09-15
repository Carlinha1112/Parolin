Aplicação Web PIB Parolin
Este é um sistema web para a Primeira Igreja Batista de Curitiba – Parolin, desenvolvido com Spring Boot, MySQL, Thymeleaf, Bootstrap e tecnologias modernas do ecossistema Java.
O objetivo é divulgar informações sobre os projetos sociais da igreja, facilitar o contato com a comunidade e gerir inscrições em atividades e eventos.

🚀 Funcionalidades
Página inicial com navegação rápida entre áreas
Projetos Sociais: listagem e páginas detalhadas de cada projeto comunitário
Inscrição: formulário para cadastro em projetos, com validação completa (incluindo campos obrigatórios condicionais para menores)
Contato: formulário de contato com validação e data de envio armazenada
Layout responsivo com Bootstrap
Persistência de dados via MySQL e Spring Data JPA
Validação personalizada (back-end e front-end)
Estrutura limpa e modular, pronta para extensão e manutenção

🛠️ Tecnologias Utilizadas
Spring Boot
Spring Data JPA
Thymeleaf
Bootstrap (via WebJars)
MySQL
Java 8+
Maven

⚙️ Como Executar
Pré-requisitos:
Java 8 ou superior
Maven
MySQL em execução local
Passos:
1. Clone o repositório:
(bash) git clone https://github.com/[seu-usuario]/[seu-repositorio].git
2. Configure a conexão do banco em src/main/resources/application.properties se necessário.
3. Instale as dependências e execute:
(bash) mvn spring-boot:run
4. Acesse a aplicação:
Abra http://localhost:8080 no seu navegador.

📚 Estrutura do Projeto
src/main/java/com/example/Parolin/
controller/ – Controllers Spring Boot (navegação e formulários)
entity/ – Entidades JPA (modelos de dados)
repository/ – Repositórios Spring Data (acesso ao banco)
service/ – Camada de serviços (lógica de negócio, validação, etc.)
src/main/resources/templates/ – Templates Thymeleaf (HTML)
src/main/resources/static/ – Recursos estáticos (CSS, imagens)

✨ Destaques
Validação robusta em ambas as pontas (front-end e back-end)
Máscara de entrada para telefone
Menu modular reutilizável com fragmentos Thymeleaf
Mensagens de sucesso/erro amigáveis
Separação clara entre apresentação, lógica e persistência
Pronto para adaptação para outras igrejas ou projetos sociais

📧 Contato
Sinta-se à vontade para contribuir ou enviar sugestões:

Carla Muller (carla.ad.muller@email.com)
Este projeto serve como ponto de partida para plataformas comunitárias usando o ecossistema Java/Spring.
