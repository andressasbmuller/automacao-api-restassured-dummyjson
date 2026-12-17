-> Automação de Testes API com RestAssured e DummyJSON  

Projeto de testes automatizados para validação de endpoints de produtos, utilizadores e autenticação, desenvolvido em Java com RestAssured e TestNG.  


Tecnologias Utilizadas  

-Java 17  
-RestAssured  
-TestNG  
-Jackson Databind    
-Maven    

Como executar:  

Para executar cenários de smoke, execute o seguinte comando no terminal: 

- mvn test -Dgroups="smoke"  

Para executar cenários de regressão, execute o seguinte comando no terminal:

- mvn test -Dgroups="regression"  

automacao-api-restassured-dummyjson/  
├── .github  
│   └── workflows  
│       └── ci.yml  
├── src  
│   ├── main  
│   │   └── resources  
│   │       └── config.properties  
│   └── test  
│       └── java  
│           └── com  
│               └── dummyjson  
│                   ├── objects  
│                   │   ├── request  
│                   │   │   ├── LoginRequest.java  
│                   │   │   └── ProductsRequest.java  
│                   │   └── response  
│                   │       ├── ErrorsResponse.java  
│                   │       ├── LoginResponse.java  
│                   │       ├── ProductsListResponse.java  
│                   │       ├── ProductsResponse.java  
│                   │       ├── StatusResponse.java  
│                   │       └── UsersListResponse.java  
│                   ├── services  
│                   │   ├── AuthService.java  
│                   │   ├── LoginService.java  
│                   │   ├── ProductsService.java  
│                   │   ├── StatusService.java  
│                   │   └── UsersService.java  
│                   ├── test  
│                   │   ├── LoginTest.java  
│                   │   ├── NegativeLoginTest.java   
│                   │   ├── NegativeProductTest.java  
│                   │   ├── ProductsTest.java  
│                   │   ├── StatusTest.java  
│                   │   └── UsersTest.java  
│                   ├── utils  
│                   │   ├── ConfigReader.java  
│                   │   ├── ProductFactory.java  
│                   │   └── RequestSpec.java  
│                   └── BaseTest.java  
├── .gitignore  
├── README.md  
└── pom.xml  

Estratégias de testes:
Foram desenvolvidos métodos de teste para validar os endpoints de autenticação, produtos, status e usuários. Os testes incluem cenários positivos e negativos, garantindo a cobertura adequada das funcionalidades da API. Além disso, validações de resposta, como códigos de status HTTP, mensagens de erro e dados retornados, foram implementadas para assegurar a conformidade com os requisitos da API.

Uso de @DataProvider (Fluxos Positivos)

Autenticação (LoginTest — @DataProvider):

- Consumo dinâmico de credenciais via ConfigReader (auth.username e auth.password), eliminando dados hardcoded no código-fonte.
- Estrutura pronta para escalabilidade: permite adicionar novos usuários futuramente sem refatorar a assinatura ou o corpo do método @Test.
- Validação de status 200 OK, geração de accessToken não nulo/não vazio e integridade dos detalhes do usuário autenticado.

Produtos (ProductsTest.productById — @DataProvider):
- Execução parametrizada com múltiplos IDs válidos (ex.: 11, 30), eliminando valores fixos (hardcoded) sem duplicar métodos de teste.
- Validação dinâmica do contrato: compara se o id retornado pela API corresponde exatamente ao parâmetro solicitado (assertEquals(product.getId(), Integer.valueOf(id))).
- Verificação de integridade dos campos obrigatórios (price maior que zero e title não vazio), mantendo a separação clara entre caminho feliz (smoke / regression) e cenários de erro (NegativeProductTest).

Produtos (ProductTest.addProduct)
- Criação de produtos com dados dinâmicos via ProductFactory, evitando valores fixos (hardcoded) e permitindo fácil manutenção.
- Validação de status 201 Created, integridade dos campos obrigatórios (price maior que zero e title não vazio) e consistência do id retornado pela API.
- Verificação de integridade dos campos obrigatórios (price maior que zero e title não vazio), mantendo a separação clara entre caminho feliz (smoke / regression) e cenários de erro (NegativeProductTest).

Cenários Negativos e Edge Cases
- Autenticação (NegativeLoginTest — @DataProvider):
  - Tentativa de login com senha incorreta (400 Bad Request — "Invalid credentials").   
  - Tentativa de login com usuário inexistente (400 Bad Request — "Invalid credentials").   
  - Envio de campos nulos ou vazios (400 Bad Request — "Username and password required").  
  
- Produtos (NegativeProductTest — @DataProvider & Edge Cases):
  - Busca por IDs inexistentes ou inválidos (0, -1, 99999) validando 404 Not Found e mensagem do contrato.   
  - Envio de payload JSON malformado (400 Bad Request — "is not valid JSON").   
  - Requisição em rota protegida (/auth/products) com token expirado (401 Unauthorized — "Invalid/Expired Token!").   
  - Requisição em rota protegida (/auth/products) sem header Authorization (401 Unauthorized — "Access Token is required").

Limitações Conhecidas do Ambiente (DummyJSON)
Respostas 5xx (Server Error): Por utilizar a API pública de terceiros DummyJSON sem camada de mock intermediária (como WireMock), cenários de falha interna de servidor (500, 502, 503) não são forçados na suíte automatizada.

Persistência e Validação de Escrita: Endpoints de criação/alteração na DummyJSON simulam o retorno de sucesso sem persistir dados em banco e sem aplicar validações rígidas de campos obrigatórios no cadastro de produtos.

Bugs identificados e sugestão de melhorias  

- Na api dummyjson.com/users fora identificados os atributos: stateCode, country, crypto e role, que não estão declarados na documentação API  
- A api dummyjson.com/auth/products não mostra produtos eletrônicos, conforme documentação, somente de outras categorias  
- As seguintes apis não tem validação de protocolo de segurança HTTPS, além disso, não possuem validação de autenticação, permitindo que qualquer usuário consiga adicionar produtos, consultar produtos e usuários, validar status da requisição e logar no sistema, mesmo sem estar autenticado:  
    - dummyjson.com/test  
    - dummyjson.com/users  
    - dummyjson.com/products  
    - dummyjson.com/products/{id}  
- Enviar a requisição da api POST https://dummyjson.com/products/add sem protocolo HTTPS está retornando status code 404 com mensagem de "Product with id 'add' not found", onde deveria haver validação e tratamento correto com status code 426 e response body "error": "HTTPS is required to access this API."  
- Enviar a requisição da api POST https://dummyjson.com/auth/login ao fazer a chamada sem protocolo HTTPS, está retornando status code "404 not found" e HTML explícito, onde deveria haver validação e tratamento correto com status code 426 e response body "error": "HTTPS is required to access this API."  
- As apis dummyjson.com/users e dummyjson.com/products, por serem listas, não possuem paginação, o que pode gerar problemas de performance e consumo de memória em casos de grande volume de dados.  
- Enviar a requisição dummyjson.com/products/{id}, está retornando status code 404 not found com a mensagem "Product with id '{id}' not found", mas deveria ter um tratamento de exceção correto, como status code 400 ou 422, com uma mensagem de erro informando que deve ser informado o id do produto que se deseja buscar.  
- Enviar a requisição da api POST https://dummyjson.com/products/add com atributos inválidos, como por exemplo, "price": -1 e "title": null, está retornando status code 201 com a mensagem de sucesso, mas deveria haver validação e tratamento correto com status code 400 ou 422, com uma mensagem de erro informando que os atributos são inválidos.  
- Enviar a requisição da api POST https://dummyjson.com/products/add sem body request, está retornando status code 201 com body response com id criado, mas deveria haver validação e tratamento correto com status code 400 ou 422, com uma mensagem de erro informando que o body request é obrigatório.  
- Enviar a requisição api https://dummyjson.com/products/add com o método GET está retornando status code 404 not found com a mensagem "Product with id 'add' not found", mas deveria haver validação e tratamento correto com status code 405 method not allowed, com uma mensagem de erro informando que o método GET não é permitido para este endpoint.  
- A api POST dummyjson.com/auth/products deveria retornar a listagem de produtos eletrônicos por usuário autenticado, mas está retornando avaliações de produtos de outras categorias, o que não condiz com a documentação da API.  
- Nos testes funcionais via Postman da api dummyjson.com/auth/products com os usuários de roles: user, moderator e admin, o retorno foi status code 200, não sendo possível validar com usuário sem autorização, pois todos os usuários possuem acesso a listagem de produtos.  
- A api POST https://dummyjson.com/products/add envia o atributo "price" com Integer, mas nas consultas de dummyjson.com/products e dummyjson.com/products/1 retornam o atributo como double.  
- Enviar a requisição da api POST https://dummyjson.com/products/add com body request mas sem o cabeçalho Content-Type: application/json, está retornando status code 201 com a mensagem de sucesso, mas deveria haver validação e tratamento correto com status code 400 ou 422, com uma mensagem de erro informando que o cabeçalho Content-Type é obrigatório.   
- A api POST https://dummyjson.com/products/add aceita o envio de atributo (title) vazio e valor negativo (price), mas deveria haver validação e tratamento correto com status code 400 ou 422, com uma mensagem de erro informando que os atributos são inválidos.