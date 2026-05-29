package backendsolution

import grails.converters.JSON

class AuthController {

    static responseFormats = ['json']

    def login() {

        def json = request.JSON

        String email = json.email
        String senha = json.senha

        if (email == "admin@email.com"
                && senha == "123456") {

            render([
                    success: true,
                    message: "Login realizado",
                    usuario: "Admin"
            ] as JSON)

        } else {

            render(
                    status: 401,
                    text: (
                            [
                                    success: false,
                                    message: "Usuário ou senha inválidos"
                            ] as JSON
                    )
            )
        }
    }
}