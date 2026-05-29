# 🛸 SolutionApp Backend

Este repositório contém o backend do projeto **SolutionApp**, desenvolvido em **Grails 7.0.11**.

O projeto principal (Android + documentação completa) está disponível no repositório abaixo:

```text
https://github.com/RaphaellaL/SolutionApp
```

## Tecnologias utilizadas

* Grails 7.0.11
* Groovy
* GORM
* MySQL
* REST API

## Executando o backend

Na raiz do projeto execute:

```bash
grails run-app
```

O backend ficará disponível em:

```text
http://localhost:8080
```

## Banco de dados

Criar banco MySQL:

```sql
CREATE DATABASE solution_app;
```

Configurar credenciais em:

```text
grails-app/conf/application.yml
```