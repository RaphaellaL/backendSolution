package backendsolution

import grails.gorm.transactions.Transactional

import static org.springframework.http.HttpStatus.*


class FuncionarioController {

    static responseFormats = ['json']

    // GET /api/funcionarios
    def index() {
        respond Funcionario.list()
    }

    // GET /api/funcionarios/{id}

    def show(Long id) {

        def funcionario = Funcionario.get(id)

        if (!funcionario) {
            render status: NOT_FOUND
            return
        }

        respond funcionario
    }


    // POST /api/funcionarios
    @Transactional
    def save() {
        def funcionario = new Funcionario(request.JSON)

        try {
            if (!funcionario.save(flush: true, failOnError: true)) {
                respond funcionario.errors, status: UNPROCESSABLE_ENTITY
            } else {
                respond funcionario, status: CREATED
            }
        } catch (Exception e) {
            render(status: INTERNAL_SERVER_ERROR, text: "Erro ao salvar funcionário: ${e.message}")
        }
    }

    // PUT /api/funcionarios/{id}
    @Transactional
    def update(Long id) {

        def funcionario = Funcionario.get(id)

        if (!funcionario) {
            render status: 404
            return
        }

        def body = request.JSON

        funcionario.nome = body.nome
        funcionario.email = body.email
        funcionario.cargo = body.cargo
        funcionario.salario = body.salario as BigDecimal

        funcionario.save(flush: true)

        render(
                status: 200,
                text: "Funcionario atualizado com sucesso"
        )
    }

    // DELETE /api/funcionarios/{id}
    @Transactional
    def delete(Long id) {

        def funcionario = Funcionario.get(id)

        if (!funcionario) {
            render status: NOT_FOUND
            return
        }

        funcionario.delete(flush: true)

        render status: NO_CONTENT
    }
}